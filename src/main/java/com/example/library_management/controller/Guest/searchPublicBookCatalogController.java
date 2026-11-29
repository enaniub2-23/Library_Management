package com.example.library_management.controller.Guest;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class searchPublicBookCatalogController
{
    @javafx.fxml.FXML
    private TableView<?> tblPublicCatalog;
    @javafx.fxml.FXML
    private Label lblFormTitle;
    @javafx.fxml.FXML
    private TableColumn<?, String> colShelfRack;
    @javafx.fxml.FXML
    private TableColumn<?, String> colAuthor;
    @javafx.fxml.FXML
    private TableColumn<?, String> colGenre;
    @javafx.fxml.FXML
    private Button btnExecuteSearch;
    @javafx.fxml.FXML
    private TableColumn<?, String> colTitle;
    @javafx.fxml.FXML
    private Label lblSearchKeyword;
    @javafx.fxml.FXML
    private TextField txtSearchKeyword;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void executeSearchOA(ActionEvent actionEvent) {
    }
}