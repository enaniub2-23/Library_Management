package com.example.library_management.controller.LibraryMember;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import nonuser.Book;
import utility.AlertGenerator;
import utility.BinaryFileHandler;
import utility.SceneSwitchingHelper;

import java.io.IOException;
import java.util.ArrayList;

public class realTimeBookAvailabilityController {
    @javafx.fxml.FXML
    private Label showAvailableQuantityLabel;
    @javafx.fxml.FXML
    private TextField isbnNoTextField;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitchingHelper.switchSceneWithData(actionEvent, "/LibraryMember/dashboardView.fxml", null);
    }

    @javafx.fxml.FXML
    public void searchButtonOnAction(ActionEvent actionEvent) {
        String isbn = isbnNoTextField.getText().trim();

        if (isbn.isEmpty()) {
            AlertGenerator.showAlert("Error", "Please enter an ISBN number.");
            return;
        }


        ArrayList<Book> bookList = BinaryFileHandler.readAll("Books.bin");
        Book matchedBook = null;

        for (Book book : bookList) {
            if (book.getIsbn().equalsIgnoreCase(isbn)) {
                matchedBook = book;
                break;
            }
        }

        if (matchedBook == null) {
            AlertGenerator.showAlert("Not Found", "No book found with ISBN: " + isbn);
            showAvailableQuantityLabel.setText("0");
            return;
        }

        int availableQuantity = matchedBook.getAvailableCopies();
        showAvailableQuantityLabel.setText(availableQuantity + " copies (" + matchedBook.getTitle() + ")");
    }
}