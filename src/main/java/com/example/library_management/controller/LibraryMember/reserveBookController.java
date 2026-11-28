package com.example.library_management.controller.LibraryMember;

import javafx.event.ActionEvent;
import javafx.scene.control.TextField;
import nonuser.Book;
import nonuser.Reservation;
import utility.AlertGenerator;
import utility.BinaryFileHandler;
import utility.SceneSwitchingHelper;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class reserveBookController {
    @javafx.fxml.FXML
    private TextField newBookIsbnTextField;
    @javafx.fxml.FXML
    private TextField memberIdTextField;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitchingHelper.switchSceneWithData(actionEvent, "/LibraryMember/dashboardView.fxml", null);
    }

    @javafx.fxml.FXML
    public void validateAndReserveNewBookButtonOnAction(ActionEvent actionEvent) {
        String memberIdText = memberIdTextField.getText().trim();
        String isbnText = newBookIsbnTextField.getText().trim();

        if (memberIdText.isEmpty() || isbnText.isEmpty()) {
            AlertGenerator.showAlert("Error", "Please enter both Member ID and ISBN.");
            return;
        }

        int memberId;
        try {
            memberId = Integer.parseInt(memberIdText);
        } catch (NumberFormatException e) {
            AlertGenerator.showAlert("Error", "Member ID must be a valid integer number.");
            return;
        }

        if (memberId <= 0) {
            AlertGenerator.showAlert("Error", "Member ID must be greater than 0.");
            return;
        }

        if (isbnText.contains(" ")) {
            AlertGenerator.showAlert("Error", "ISBN cannot contain spaces.");
            return;
        }

        ArrayList<Book> bookList = BinaryFileHandler.readAll("Books.bin");
        Book targetBook = null;
        for (Book b : bookList) {
            if (b.getIsbn().equals(isbnText)) {
                targetBook = b;
                break;
            }
        }

        if (targetBook == null) {
            AlertGenerator.showAlert("Error", "No book found with ISBN: " + isbnText);
            return;
        }

        if (targetBook.getAvailableCopies() > 0) {
            AlertGenerator.showAlert("Available", "This book currently has " + targetBook.getAvailableCopies() + " copies available! You can borrow it directly instead of reserving.");
            return;
        }

        ArrayList<Reservation> resList = BinaryFileHandler.readAll("Reservations.bin");
        int currentQueueCount = 0;

        for (Reservation res : resList) {
            if (res.getIsbn().equals(isbnText) && "PENDING".equalsIgnoreCase(res.getStatus())) {
                currentQueueCount++;
                if (res.getMemberId() == memberId) {
                    AlertGenerator.showAlert("Error", "You already have an active reservation for this book.");
                    return;
                }
            }
        }

        String resId = "RES-" + (101 + resList.size());
        int queuePosition = currentQueueCount + 1;

        Reservation newReservation = new Reservation(
                resId,
                memberId,
                isbnText,
                LocalDate.now(),
                queuePosition,
                "PENDING"
        );

        BinaryFileHandler.appendObject("Reservations.bin", newReservation);

        AlertGenerator.showAlert("Success",
                "Book reserved successfully!\nReservation ID: " + resId +
                        "\nBook: " + targetBook.getTitle() +
                        "\nQueue Position: " + queuePosition);

        memberIdTextField.clear();
        newBookIsbnTextField.clear();
    }
}