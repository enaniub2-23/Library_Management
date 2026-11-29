package com.example.library_management.controller.BookAcquistionOfficer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class identifyRequiredNewBooksFromWishlistController
{
    @javafx.fxml.FXML
    private Label lblHeading;
    @javafx.fxml.FXML
    private TableColumn<?, String> colBookTitle;
    @javafx.fxml.FXML
    private Label lblStatusTitle;
    @javafx.fxml.FXML
    private Label lblThreshold;
    @javafx.fxml.FXML
    private ComboBox<String> cmbDemandThreshold;
    @javafx.fxml.FXML
    private TableView<?> tblWishlist;
    @javafx.fxml.FXML
    private TableColumn<?, Integer> colRequestCount;
    @javafx.fxml.FXML
    private TableColumn<?, String> colCategory;
    @javafx.fxml.FXML
    private Label lblStatus;
    @javafx.fxml.FXML
    private Button btnFetchDemandData;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void fetchDemandDataOA(ActionEvent actionEvent) {
    }
}