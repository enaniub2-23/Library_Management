package com.example.library_management.controller.LibraryMember;

import javafx.event.ActionEvent;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import user.LibraryMember;
import utility.AlertGenerator;
import utility.BinaryFileHandler;
import utility.SceneSwitchingHelper;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class applyForLibraryMembershipController {
    @javafx.fxml.FXML
    private TextField phoneTextField;
    @javafx.fxml.FXML
    private TextField nidTextField;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private TextArea addressTextArea;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitchingHelper.switchSceneWithData(actionEvent, "/LibraryMember/dashboardView.fxml", null);
    }

    @javafx.fxml.FXML
    public void validateAndSubmitButtonOnAction(ActionEvent actionEvent) {
        String name = nameTextField.getText().trim();
        String phoneText = phoneTextField.getText().trim();
        String nidText = nidTextField.getText().trim();
        String address = addressTextArea.getText().trim();

        if (name.isEmpty() || phoneText.isEmpty() || nidText.isEmpty() || address.isEmpty()) {
            AlertGenerator.showAlert("Error", "Please fill in all fields.");
            return;
        }

        if (!phoneText.matches("\\d{11}")) {
            AlertGenerator.showAlert("Error", "Phone number must be 11 digits (e.g., 017XXXXXXXX).");
            return;
        }

        long nid;
        try {
            nid = Long.parseLong(nidText);
            if (nid <= 0) {
                AlertGenerator.showAlert("Error", "NID must be a positive number.");
                return;
            }
        } catch (NumberFormatException e) {
            AlertGenerator.showAlert("Error", "NID must be a valid number.");
            return;
        }

        ArrayList<LibraryMember> memberList = BinaryFileHandler.readAll("Members.bin");
        int nextId = 1001;

        for (LibraryMember member : memberList) {
            if (member.getNid() == nid) {
                AlertGenerator.showAlert("Error", "A member with this NID already exists!");
                return;
            }
            if (member.getPhoneNo().equals(phoneText)) {
                AlertGenerator.showAlert("Error", "A member with this phone number already exists!");
                return;
            }
            if (member.getId() >= nextId) {
                nextId = member.getId() + 1;
            }
        }

        String cardNo = "CARD-" + nextId;
        String defaultEmail = name.toLowerCase().replaceAll("\\s+", "") + nextId + "@email.com";
        String defaultPassword = "pass" + nextId;

        LibraryMember newMember = new LibraryMember(
                nextId,
                nid,
                name,
                phoneText,
                defaultEmail,
                defaultPassword,
                cardNo,
                "Regular",
                LocalDate.now().plusYears(1),
                0
        );

        BinaryFileHandler.appendObject("Members.bin", newMember);

        AlertGenerator.showAlert("Success",
                "Membership approved & saved!\nMember ID: " + nextId +
                        "\nCard No: " + cardNo +
                        "\nDefault Password: " + defaultPassword);

        nameTextField.clear();
        phoneTextField.clear();
        nidTextField.clear();
        addressTextArea.clear();
    }
}