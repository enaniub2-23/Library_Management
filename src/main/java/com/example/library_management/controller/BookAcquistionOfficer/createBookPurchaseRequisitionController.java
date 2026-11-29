package com.example.library_management.controller.BookAcquistionOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class createBookPurchaseRequisitionController
{
    @javafx.fxml.FXML
    private Label lblCategory;
    @javafx.fxml.FXML
    private TableColumn<?, Integer> colQuantity;
    @javafx.fxml.FXML
    private TableView<?> tblRequisitions;
    @javafx.fxml.FXML
    private Label lblAuthor;
    @javafx.fxml.FXML
    private Label lblStatusTitle;
    @javafx.fxml.FXML
    private TextField txtQuantity;
    @javafx.fxml.FXML
    private Button btnSubmitRequisition;
    @javafx.fxml.FXML
    private Label lblStatus;
    @javafx.fxml.FXML
    private Button btnValidateQuantities;
    @javafx.fxml.FXML
    private TextField txtAuthor;
    @javafx.fxml.FXML
    private TableColumn<?, Double> colEstimatedPrice;
    @javafx.fxml.FXML
    private Label lblEstimatedPrice;
    @javafx.fxml.FXML
    private ComboBox<String> cmbCategory;
    @javafx.fxml.FXML
    private Label lblFormTitle;
    @javafx.fxml.FXML
    private TableColumn<?, String> colRequisitionId;
    @javafx.fxml.FXML
    private Button btnCheckCatalog;
    @javafx.fxml.FXML
    private TableColumn<?, String> colBookTitle;
    @javafx.fxml.FXML
    private Label lblQuantity;
    @javafx.fxml.FXML
    private TextField txtEstimatedPrice;
    @javafx.fxml.FXML
    private Label lblTitle;
    @javafx.fxml.FXML
    private TextField txtTitle;
    @javafx.fxml.FXML
    private TableColumn<?, String> colStatus;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void checkCatalogOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void validateQuantitiesOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void submitRequisitionOA(ActionEvent actionEvent) {
    }
}