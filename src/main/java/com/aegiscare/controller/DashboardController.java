package com.aegiscare.controller;

import com.aegiscare.Main;
import com.aegiscare.service.HospitalService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class DashboardController {

    @FXML private Label welcomeLabel;
    @FXML private Label emergencyCountLabel;
    @FXML private Label regularCountLabel;
    @FXML private Label treatedCountLabel;

    private final HospitalService service = HospitalService.getInstance();

    @FXML
    public void initialize() {
        if (service.getCurrentUser() != null) {
            welcomeLabel.setText("Welcome, " + service.getCurrentUser().getFullName());
        }
        refreshStats();
    }

    private void refreshStats() {
        emergencyCountLabel.setText(String.valueOf(service.getEmergencyCount()));
        regularCountLabel.setText(String.valueOf(service.getRegularCount()));
        treatedCountLabel.setText(String.valueOf(service.getTreatedTodayCount()));
    }

    @FXML public void goToAddPatient() { Main.switchScene("add_patient"); }
    @FXML public void goToEmergencyQueue() { Main.switchScene("emergency_queue"); }
    @FXML public void goToRegularQueue() { Main.switchScene("regular_queue"); }
    @FXML public void goToHistory() { Main.switchScene("history"); }

    @FXML
    public void handleLogout() {
        service.logout();
        Main.switchScene("login");
    }
}
