package com.example.library_management.controller.Guest;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class checkMembershipRequirementAndFeeStructureController
{
    @javafx.fxml.FXML
    private Label lblFormTitle;
    @javafx.fxml.FXML
    private Button btnCalculateFees;
    @javafx.fxml.FXML
    private TextArea txtMembershipDetails;
    @javafx.fxml.FXML
    private Label lblApplicantCategory;
    @javafx.fxml.FXML
    private Label lblMembershipInformation;
    @javafx.fxml.FXML
    private ComboBox<String> cmbApplicantCategory;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void calculateFeesOA(ActionEvent actionEvent) {
    }
}