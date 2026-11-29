package com.example.library_management.controller.BookAcquistionOfficer;

import javafx.event.ActionEvent;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;

public class generateMonthlyAcquisitionBudgetReportController
{
    @javafx.fxml.FXML
    private CategoryAxis xAxisExpenses;
    @javafx.fxml.FXML
    private Label lblYear;
    @javafx.fxml.FXML
    private Label lblStatusTitle;
    @javafx.fxml.FXML
    private ComboBox<String> cmbYear;
    @javafx.fxml.FXML
    private NumberAxis yAxisExpenses;
    @javafx.fxml.FXML
    private Label lblStatus;
    @javafx.fxml.FXML
    private PieChart pieChartExpenses;
    @javafx.fxml.FXML
    private ComboBox<String> cmbMonth;
    @javafx.fxml.FXML
    private Label lblTotalExpensesTitle;
    @javafx.fxml.FXML
    private TableView<?> tblMonthlyReport;
    @javafx.fxml.FXML
    private TableColumn<?, String> colAcquisitionDate;
    @javafx.fxml.FXML
    private Label lblFormTitle;
    @javafx.fxml.FXML
    private Label lblMonth;
    @javafx.fxml.FXML
    private TableColumn<?, Double> colTotalExpense;
    @javafx.fxml.FXML
    private TableColumn<?, String> colVendor;
    @javafx.fxml.FXML
    private BarChart<?, ?> barChartExpenses;
    @javafx.fxml.FXML
    private TableColumn<?, String> colPONumber;
    @javafx.fxml.FXML
    private Button btnGenerateReport;
    @javafx.fxml.FXML
    private Label lblTotalExpenses;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void generateReportOA(ActionEvent actionEvent) {
    }
}