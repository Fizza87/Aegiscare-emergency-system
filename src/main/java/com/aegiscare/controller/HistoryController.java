package com.aegiscare.controller;

import com.aegiscare.Main;
import com.aegiscare.datastructures.CustomList;
import com.aegiscare.model.Patient;
import com.aegiscare.service.HospitalService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class HistoryController {

    @FXML private TableView<Patient> table;
    @FXML private TableColumn<Patient, Integer> idColumn;
    @FXML private TableColumn<Patient, String> nameColumn;
    @FXML private TableColumn<Patient, String> typeColumn;
    @FXML private TableColumn<Patient, String> conditionColumn;
    @FXML private TableColumn<Patient, String> severityColumn;
    @FXML private TableColumn<Patient, String> treatmentTimeColumn;
    @FXML private Label emptyLabel;
    @FXML private Label countLabel;

    private final HospitalService service = HospitalService.getInstance();

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        typeColumn.setCellValueFactory(data ->
                new javafx.beans.property.SimpleStringProperty(
                        data.getValue().isEmergency() ? "Emergency" : "Regular"));
        conditionColumn.setCellValueFactory(new PropertyValueFactory<>("condition"));
        severityColumn.setCellValueFactory(new PropertyValueFactory<>("severityLabel"));
        treatmentTimeColumn.setCellValueFactory(new PropertyValueFactory<>("treatmentTime"));

        refreshTable();
    }

    private void refreshTable() {
        CustomList<Patient> history = service.getTreatmentHistory();
        ObservableList<Patient> items = FXCollections.observableArrayList();
        for (int i = 0; i < history.size(); i++) {
            items.add(history.get(i));
        }
        table.setItems(items);

        boolean empty = items.isEmpty();
        emptyLabel.setVisible(empty);
        table.setVisible(!empty);
        countLabel.setText(items.size() + " patient(s) treated");
    }

    @FXML
    public void handleRefresh() {
        refreshTable();
    }

    @FXML
    public void goBack() {
        Main.switchScene("dashboard");
    }
}
