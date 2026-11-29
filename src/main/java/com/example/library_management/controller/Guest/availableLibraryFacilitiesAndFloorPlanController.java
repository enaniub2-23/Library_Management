package com.example.library_management.controller.Guest;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;

public class availableLibraryFacilitiesAndFloorPlanController
{
    @javafx.fxml.FXML
    private
    Label lblSelectFloor;
    @javafx.fxml.FXML
    private Label lblFacilityDetailsTitle;
    @javafx.fxml.FXML
    private Label lblFormTitle;
    @javafx.fxml.FXML
    private Button btnFetchLayout;
    @javafx.fxml.FXML
    private ComboBox<String> cmbFloor;
    @javafx.fxml.FXML
    private ImageView imgFloorMap;
    @javafx.fxml.FXML
    private Button btnValidateFloor;
    @javafx.fxml.FXML
    private Label lblFloorPlanTitle;
    @javafx.fxml.FXML
    private TextArea txtFacilityDetails;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void fetchLayoutOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void validateFloorOA(ActionEvent actionEvent) {
    }
}