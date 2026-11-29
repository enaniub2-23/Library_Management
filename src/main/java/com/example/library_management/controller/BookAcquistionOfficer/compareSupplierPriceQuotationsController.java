package com.example.library_management.controller.BookAcquistionOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class compareSupplierPriceQuotationsController
{
    @javafx.fxml.FXML
    private Label lblRequisitionId;
    @javafx.fxml.FXML
    private Label lblLowestVendorTitle;
    @javafx.fxml.FXML
    private Label lblStatusTitle;
    @javafx.fxml.FXML
    private Label lblTotalSavings;
    @javafx.fxml.FXML
    private Label lblLowestQuotation;
    @javafx.fxml.FXML
    private TableColumn<?, String> colVendorName;
    @javafx.fxml.FXML
    private Label lblTotalSavingsTitle;
    @javafx.fxml.FXML
    private Label lblStatus;
    @javafx.fxml.FXML
    private Button btnFetchQuotations;
    @javafx.fxml.FXML
    private Label lblLowestQuotationTitle;
    @javafx.fxml.FXML
    private Label lblFormTitle;
    @javafx.fxml.FXML
    private Label lblLowestVendor;
    @javafx.fxml.FXML
    private TableColumn<?, Double> colPrice;
    @javafx.fxml.FXML
    private ComboBox<String> cmbRequisitionId;
    @javafx.fxml.FXML
    private TableView<?> tblQuotationComparison;
    @javafx.fxml.FXML
    private TableColumn<?, Integer> colDeliveryDays;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void fetchQuotationsOA(ActionEvent actionEvent) {
    }
}