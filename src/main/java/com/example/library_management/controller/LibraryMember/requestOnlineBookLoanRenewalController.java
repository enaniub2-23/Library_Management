package com.example.library_management.controller.LibraryMember;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import nonuser.Loantransaction;
import nonuser.Reservation;
import utility.AlertGenerator;
import utility.BinaryFileHandler;
import utility.SceneSwitchingHelper;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

public class requestOnlineBookLoanRenewalController {
    @javafx.fxml.FXML
    private TextField memberIdTextField;
    @javafx.fxml.FXML
    private TextField transactionIdTextField;
    @javafx.fxml.FXML
    private TextField isbnNoTextField;
    @javafx.fxml.FXML
    private Label showActiveLoanLabel;

    private boolean isLoanVerified = false;
    private Loantransaction verifiedLoan = null;

    @javafx.fxml.FXML
    public void initialize() {
        // ভেরিফাই করার পর ইউজার কোনো ফিল্ড পরিবর্তন করলে আবার ভেরিফাই করতে বাধ্য হবে
        memberIdTextField.textProperty().addListener((obs, oldVal, newVal) -> resetVerification());
        transactionIdTextField.textProperty().addListener((obs, oldVal, newVal) -> resetVerification());
        isbnNoTextField.textProperty().addListener((obs, oldVal, newVal) -> resetVerification());
    }

    private void resetVerification() {
        isLoanVerified = false;
        verifiedLoan = null;
        showActiveLoanLabel.setText("");
    }

    @javafx.fxml.FXML
    public void backToDashboardButtonOnAction(ActionEvent actionEvent) throws IOException {
        SceneSwitchingHelper.switchSceneWithData(actionEvent, "/LibraryMember/dashboardView.fxml", null);
    }

    private boolean validateInputs() {
        String memberIdText = memberIdTextField.getText().trim();
        String txId = transactionIdTextField.getText().trim();
        String isbnText = isbnNoTextField.getText().trim();

        if (memberIdText.isEmpty() || txId.isEmpty() || isbnText.isEmpty()) {
            AlertGenerator.showAlert("Error", "Please fill in Member ID, Transaction ID, and ISBN.");
            return false;
        }

        int memberId;
        try {
            memberId = Integer.parseInt(memberIdText);
        } catch (NumberFormatException e) {
            AlertGenerator.showAlert("Error", "Member ID must be a valid integer number.");
            return false;
        }

        if (memberId <= 0) {
            AlertGenerator.showAlert("Error", "Member ID must be greater than 0.");
            return false;
        }

        return true;
    }

    @javafx.fxml.FXML
    public void verifyAndCheckLoanButtonOnAction(ActionEvent actionEvent) {
        resetVerification();

        if (!validateInputs()) {
            return;
        }

        int memberId = Integer.parseInt(memberIdTextField.getText().trim());
        String txId = transactionIdTextField.getText().trim();
        String isbnText = isbnNoTextField.getText().trim();

        ArrayList<Loantransaction> txList = BinaryFileHandler.readAll("Transactions.bin");
        Loantransaction matchedLoan = null;

        for (Loantransaction tx : txList) {
            if (tx.getTransactionId().equalsIgnoreCase(txId)
                    && tx.getMemberId() == memberId
                    && tx.getIsbn().equals(isbnText)) {
                matchedLoan = tx;
                break;
            }
        }

        if (matchedLoan == null) {
            showActiveLoanLabel.setText("No matching loan found.");
            AlertGenerator.showAlert("Error", "No matching loan found with these details.");
            return;
        }

        if (!"ISSUED".equalsIgnoreCase(matchedLoan.getStatus())) {
            showActiveLoanLabel.setText("Loan Status: " + matchedLoan.getStatus() + " (Not Eligible)");
            AlertGenerator.showAlert("Error", "Only active ISSUED loans can be renewed.");
            return;
        }

        if (matchedLoan.getDueDate().isBefore(LocalDate.now())) {
            showActiveLoanLabel.setText("Loan Overdue! Due was: " + matchedLoan.getDueDate());
            AlertGenerator.showAlert("Error", "Overdue loans cannot be renewed online.");
            return;
        }

        isLoanVerified = true;
        verifiedLoan = matchedLoan;
        showActiveLoanLabel.setText("Eligible! Current Due Date: " + matchedLoan.getDueDate());
        AlertGenerator.showAlert("Verified", "Loan verified successfully! Current Due Date: " + matchedLoan.getDueDate());
    }

    @javafx.fxml.FXML
    public void requestRenewalButtOnAction(ActionEvent actionEvent) {
        if (!validateInputs()) {
            return;
        }

        if (!isLoanVerified || verifiedLoan == null) {
            AlertGenerator.showAlert("Error", "Please verify and check the loan first.");
            return;
        }

        String isbnText = isbnNoTextField.getText().trim();

        ArrayList<Reservation> resList = BinaryFileHandler.readAll("Reservations.bin");
        for (Reservation res : resList) {
            if (res.getIsbn().equals(isbnText) && "PENDING".equalsIgnoreCase(res.getStatus())) {
                AlertGenerator.showAlert("Cannot Renew", "Another member has reserved this book. Renewal is not allowed.");
                return;
            }
        }

        ArrayList<Loantransaction> txList = BinaryFileHandler.readAll("Transactions.bin");
        LocalDate updatedDueDate = null;

        for (Loantransaction tx : txList) {
            if (tx.getTransactionId().equalsIgnoreCase(verifiedLoan.getTransactionId())) {
                updatedDueDate = tx.getDueDate().plusDays(7);
                tx.setDueDate(updatedDueDate);
                break;
            }
        }

        BinaryFileHandler.rewriteAll("Transactions.bin", txList);

        AlertGenerator.showAlert("Success", "Book loan renewed for 7 days!\nNew Due Date: " + updatedDueDate);

        memberIdTextField.clear();
        transactionIdTextField.clear();
        isbnNoTextField.clear();
        resetVerification();
    }
}