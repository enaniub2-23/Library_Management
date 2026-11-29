package com.example.library_management.controller.BookAcquistionOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class manageSupplierAndVendorContactRecordsController
{
    @javafx.fxml.FXML
    private TextField txtPhone;
    @javafx.fxml.FXML
    private Button btnCheckDuplicateSupplier;
    @javafx.fxml.FXML
    private Button btnSaveVendorRecord;
    @javafx.fxml.FXML
    private TextField txtSupplierName;
    @javafx.fxml.FXML
    private TableColumn<?, String> colSupplierId;
    @javafx.fxml.FXML
    private TableColumn<?, String> colPhone;
    @javafx.fxml.FXML
    private Label lblStatusTitle;
    @javafx.fxml.FXML
    private Button btnValidateContactInfo;
    @javafx.fxml.FXML
    private TextField txtEmail;
    @javafx.fxml.FXML
    private Label lblEmail;
    @javafx.fxml.FXML
    private Label lblSupplierName;
    @javafx.fxml.FXML
    private Label lblStatus;
    @javafx.fxml.FXML
    private TableColumn<?, String> colEmail;
    @javafx.fxml.FXML
    private Label lblFormTitle;
    @javafx.fxml.FXML
    private TableView<?> tblSuppliers;
    @javafx.fxml.FXML
    private TableColumn<?, String> colSupplierName;
    @javafx.fxml.FXML
    private Label lblPhone;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void saveVendorRecordOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void checkDuplicateSupplierOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void validateContactInfoOA(ActionEvent actionEvent) {
    }
}