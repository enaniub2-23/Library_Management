package com.example.library_management.controller.BookAcquistionOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class placeOfficialPurchaseOrderController
{
    @javafx.fxml.FXML
    private TextField txtDeliveryTerms;
    @javafx.fxml.FXML
    private Label lblConfirmation;
    @javafx.fxml.FXML
    private Label lblStatusTitle;
    @javafx.fxml.FXML
    private Label lblConfirmationTitle;
    @javafx.fxml.FXML
    private Label lblDeliveryDeadline;
    @javafx.fxml.FXML
    private TableColumn<?, String> colVendorName;
    @javafx.fxml.FXML
    private DatePicker dpDeliveryDeadline;
    @javafx.fxml.FXML
    private Label lblStatus;
    @javafx.fxml.FXML
    private Label lblFormTitle;
    @javafx.fxml.FXML
    private Button btnIssuePurchaseOrder;
    @javafx.fxml.FXML
    private Label lblDeliveryTerms;
    @javafx.fxml.FXML
    private TableColumn<?, Double> colPrice;
    @javafx.fxml.FXML
    private Button btnConfirmPurchaseOrder;
    @javafx.fxml.FXML
    private TableView<?> tblWinningQuotations;
    @javafx.fxml.FXML
    private TableColumn<?, Integer> colDeliveryDays;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void confirmPurchaseOrderOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void issuePurchaseOrderOA(ActionEvent actionEvent) {
    }
}