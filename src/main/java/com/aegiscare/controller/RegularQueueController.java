package com.aegiscare.controller;

import com.aegiscare.Main;
import com.aegiscare.model.Patient;
import com.aegiscare.service.HospitalService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class RegularQueueController {

    @FXML private TableView<Patient> table;
    @FXML private TableColumn<Patient, Integer> idColumn;
    @FXML private TableColumn<Patient, String> nameColumn;
    @FXML private TableColumn<Patient, Integer> ageColumn;
    @FXML private TableColumn<Patient, String> genderColumn;
    @FXML private TableColumn<Patient, String> conditionColumn;
    @FXML private TableColumn<Patient, String> contactColumn;
    @FXML private Label emptyLabel;
    @FXML private Label countLabel;

    private final HospitalService service = HospitalService.getInstance();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        ageColumn.setCellValueFactory(new PropertyValueFactory<>("age"));
        genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender"));
        conditionColumn.setCellValueFactory(new PropertyValueFactory<>("condition"));
        contactColumn.setCellValueFactory(new PropertyValueFactory<>("contactNumber"));

        refreshTable();
    }

    private void refreshTable() {
        Patient[] snapshot = service.getRegularQueueSnapshot();
        ObservableList<Patient> items = FXCollections.observableArrayList(snapshot);
        table.setItems(items);

        boolean empty = snapshot.length == 0;
        emptyLabel.setVisible(empty);
        table.setVisible(!empty);
        countLabel.setText(snapshot.length + " patient(s) waiting");
    }

    @FXML
    public void handleTreatNext() {
        Patient treated = service.treatNextRegularPatient();
        if (treated == null) {
            showAlert("No regular patients are currently waiting.");
        } else {
            showAlert("Now treating: " + treated.getName());
        }
        refreshTable();
    }

    @FXML
    public void handleRefresh() {
        refreshTable();
    }

    @FXML
    public void goBack() {
        Main.switchScene("dashboard");
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("AegisCare");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
