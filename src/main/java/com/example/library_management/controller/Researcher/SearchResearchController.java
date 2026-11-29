package com.example.library_management.controller.Researcher;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class SearchResearchController
{
    @javafx.fxml.FXML
    private TextField researchTopicTF;
    @javafx.fxml.FXML
    private ComboBox wingCB;
    @javafx.fxml.FXML
    private TableView volumeTableView;
    @javafx.fxml.FXML
    private TableColumn classificationCOL;
    @javafx.fxml.FXML
    private TableColumn libraryWingCOL;
    @javafx.fxml.FXML
    private TableColumn volumeTitleCOL;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void searchButtonOA(ActionEvent actionEvent) {
    }
}