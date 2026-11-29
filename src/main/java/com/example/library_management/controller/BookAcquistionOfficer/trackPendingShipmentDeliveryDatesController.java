package com.example.library_management.controller.BookAcquistionOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class trackPendingShipmentDeliveryDatesController
{
    @javafx.fxml.FXML
    private ComboBox<String> cmbShipmentStatus;
    @javafx.fxml.FXML
    private TableColumn<?, String> colExpectedDate;
    @javafx.fxml.FXML
    private Label lblFormTitle;
    @javafx.fxml.FXML
    private Button btnFilterShipments;
    @javafx.fxml.FXML
    private TableColumn<?, String> colVendor;
    @javafx.fxml.FXML
    private TableView<?> tblShipments;
    @javafx.fxml.FXML
    private Label lblStatusTitle;
    @javafx.fxml.FXML
    private Label lblDaysRemainingTitle;
    @javafx.fxml.FXML
    private TableColumn<?, String> colPONumber;
    @javafx.fxml.FXML
    private Label lblShipmentStatus;
    @javafx.fxml.FXML
    private Label lblStatus;
    @javafx.fxml.FXML
    private Label lblDaysRemaining;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void filterShipmentsOA(ActionEvent actionEvent) {
    }
}