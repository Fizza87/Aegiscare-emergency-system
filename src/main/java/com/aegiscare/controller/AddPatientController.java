package com.aegiscare.controller;

import com.aegiscare.Main;
import com.aegiscare.model.Patient;
import com.aegiscare.service.HospitalService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AddPatientController {

    @FXML private TextField nameField;
    @FXML private TextField ageField;
    @FXML private ComboBox<String> genderBox;
    @FXML private TextField conditionField;
    @FXML private TextField contactField;
    @FXML private ToggleGroup patientTypeGroup;
    @FXML private RadioButton emergencyRadio;
    @FXML private RadioButton regularRadio;
    @FXML private ComboBox<String> severityBox;
    @FXML private Label messageLabel;

    private final HospitalService service = HospitalService.getInstance();

    @FXML
    public void initialize() {
        genderBox.getItems().addAll("Male", "Female", "Other");
        severityBox.getItems().addAll(
                "5 - Critical",
                "4 - Severe",
                "3 - Moderate",
                "2 - Mild",
                "1 - Minor"
        );
        severityBox.setDisable(false);

        // Only ask for severity when "Emergency" is selected
        emergencyRadio.setOnAction(e -> severityBox.setDisable(false));
        regularRadio.setOnAction(e -> severityBox.setDisable(true));
    }

    @FXML
    public void handleAddPatient() {
        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String gender = genderBox.getValue();
        String condition = conditionField.getText().trim();
        String contact = contactField.getText().trim();
        boolean isEmergency = emergencyRadio.isSelected();

        if (name.isEmpty() || ageText.isEmpty() || gender == null || condition.isEmpty()) {
            showMessage("Please fill in all required fields.", true);
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
            if (age <= 0 || age > 130) {
                showMessage("Please enter a valid age.", true);
                return;
            }
        } catch (NumberFormatException e) {
            showMessage("Age must be a number.", true);
            return;
        }

        int severity = 0;
        if (isEmergency) {
            if (severityBox.getValue() == null) {
                showMessage("Please select a severity level.", true);
                return;
            }
            severity = Integer.parseInt(severityBox.getValue().substring(0, 1));
        }

        Patient patient = new Patient(name, age, gender, condition, contact, severity, isEmergency);
        service.addPatient(patient);

        showMessage("Patient \"" + name + "\" added successfully to the "
                + (isEmergency ? "Emergency" : "Regular") + " queue.", false);
        clearForm();
    }

    private void clearForm() {
        nameField.clear();
        ageField.clear();
        genderBox.setValue(null);
        conditionField.clear();
        contactField.clear();
        severityBox.setValue(null);
        // NOTE: We intentionally do NOT reset the Emergency/Regular radio buttons here.
        // Previously this forced the type back to "Emergency" after every submission,
        // which silently misfiled patients into the wrong queue if you were adding
        // several Regular patients in a row. We just keep the severity box in sync
        // with whichever type is currently selected.
        severityBox.setDisable(regularRadio.isSelected());
    }

    @FXML
    public void goBack() {
        Main.switchScene("dashboard");
    }

    private void showMessage(String message, boolean isError) {
        messageLabel.setText(message);
        messageLabel.getStyleClass().removeAll("success-text", "error-text");
        messageLabel.getStyleClass().add(isError ? "error-text" : "success-text");
        messageLabel.setVisible(true);
    }
}