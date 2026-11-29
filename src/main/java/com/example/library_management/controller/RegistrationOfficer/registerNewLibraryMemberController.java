package com.example.library_management.controller.RegistrationOfficer;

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

public class registerNewLibraryMemberController {
    @javafx.fxml.FXML
    private TextField phoneTextField;
    @javafx.fxml.FXML
    private TextField nIDTextField;
    @javafx.fxml.FXML
    private TextField nameTextField;
    @javafx.fxml.FXML
    private TextArea addressTextArea;
    @javafx.fxml.FXML
    private TextField memberIdTextField;
    @javafx.fxml.FXML
    private TextField passwordTextField;
    @javafx.fxml.FXML
    private TextField cardNoTextField;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void validateAndConfirmRegistrationButtonOnAction(ActionEvent actionEvent) {
        String memberIdText = memberIdTextField.getText().trim();
        String name = nameTextField.getText().trim();
        String phone = phoneTextField.getText().trim();
        String nidText = nIDTextField.getText().trim();
        String address = addressTextArea.getText().trim();
        String password = passwordTextField.getText().trim();
        String cardNo = cardNoTextField.getText().trim();

        if (memberIdText.isEmpty() || name.isEmpty() || phone.isEmpty() || nidText.isEmpty()
                || address.isEmpty() || password.isEmpty() || cardNo.isEmpty()) {
            AlertGenerator.showAlert("Error", "All fields must be filled out.");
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

        int nid;
        try {
            nid = Integer.parseInt(nidText);
        } catch (NumberFormatException e) {
            AlertGenerator.showAlert("Error", "NID must be a valid integer number.");
            return;
        }

        if (nid <= 0) {
            AlertGenerator.showAlert("Error", "NID must be greater than 0.");
            return;
        }

        ArrayList<LibraryMember> memberList = BinaryFileHandler.readAll("Members.bin");
        for (LibraryMember m : memberList) {
            if (m.getId() == memberId) {
                AlertGenerator.showAlert("Error", "Member ID " + memberId + " already exists.");
                return;
            }
            if (m.getNid() == nid) {
                AlertGenerator.showAlert("Error", "A member with this NID is already registered.");
                return;
            }
            if (m.getMemberCardNo().equalsIgnoreCase(cardNo)) {
                AlertGenerator.showAlert("Error", "Card No " + cardNo + " is already assigned.");
                return;
            }
        }

        String defaultEmail = name.toLowerCase().replaceAll("\\s+", "") + "@email.com";

        LibraryMember newMember = new LibraryMember(
                memberId,
                nid,
                name,
                phone,
                defaultEmail,
                password,
                cardNo,
                "Regular",
                LocalDate.now().plusYears(1),
                0
        );

        BinaryFileHandler.appendObject("Members.bin", newMember);

        AlertGenerator.showAlert("Success",
                "New library member registered successfully!\nMember ID: " + memberId +
                        "\nCard No: " + cardNo);

        memberIdTextField.clear();
        nameTextField.clear();
        phoneTextField.clear();
        nIDTextField.clear();
        addressTextArea.clear();
        passwordTextField.clear();
        cardNoTextField.clear();
    }

    @javafx.fxml.FXML
    public void backToDashBoardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitchingHelper.switchSceneWithData(actionEvent, "/RegistrationOfficer/dashboardView.fxml", null);
    }
}