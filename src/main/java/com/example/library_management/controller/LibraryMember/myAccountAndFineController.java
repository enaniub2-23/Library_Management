package com.example.library_management.controller.LibraryMember;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import nonuser.Fine;
import user.LibraryMember;
import utility.AlertGenerator;
import utility.BinaryFileHandler;
import utility.SceneSwitchingHelper;

import java.io.IOException;
import java.util.ArrayList;

public class myAccountAndFineController {
    @javafx.fxml.FXML
    private TextField memberIdTextField;
    @javafx.fxml.FXML
    private Label showTotalDueFineLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitchingHelper.switchSceneWithData(actionEvent, "/LibraryMember/dashboardView.fxml", null);
    }

    @javafx.fxml.FXML
    public void calculateAllDueFineButtonOnAction(ActionEvent actionEvent) {
        String memberIdText = memberIdTextField.getText().trim();

        if (memberIdText.isEmpty()) {
            AlertGenerator.showAlert("Error", "Please enter your Member ID.");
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

        ArrayList<LibraryMember> memberList = BinaryFileHandler.readAll("Members.bin");
        boolean memberExists = false;
        for (LibraryMember member : memberList) {
            if (member.getId() == memberId) {
                memberExists = true;
                break;
            }
        }

        if (!memberExists) {
            AlertGenerator.showAlert("Error", "No member found with ID: " + memberId);
            showTotalDueFineLabel.setText("0.00 BDT");
            return;
        }

        ArrayList<Fine> fineList = BinaryFileHandler.readAll("Fines.bin");
        double totalDueFine = 0.0;

        for (Fine fine : fineList) {
            if (fine.getMemberId() == memberId && !fine.isPaid()) {
                totalDueFine += fine.getAmount();
            }
        }

        showTotalDueFineLabel.setText(String.format("%.2f BDT", totalDueFine));
    }
}