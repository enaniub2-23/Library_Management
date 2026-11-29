package com.example.library_management.controller.Guest;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.event.ActionEvent;

public class libraryRulesAndGuidelinesController
{
    @javafx.fxml.FXML
    private Button btnFilterRules;
    @javafx.fxml.FXML
    private Label lblFormTitle;
    @javafx.fxml.FXML
    private TextArea txtPolicyInformation;
    @javafx.fxml.FXML
    private Label lblPolicyCategory;
    @javafx.fxml.FXML
    private ComboBox cmbPolicyCategory;
    @javafx.fxml.FXML
    private Button btnFetchPolicy;
    @javafx.fxml.FXML
    private Label lblPolicyInformation;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void filterRulesOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void fetchPolicyOA(ActionEvent actionEvent) {
    }
}