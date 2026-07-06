package com.aegiscare.controller;

import com.aegiscare.Main;
import com.aegiscare.service.HospitalService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegisterController {

    @FXML private TextField fullNameField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label messageLabel;

    private final HospitalService service = HospitalService.getInstance();

    @FXML
    public void handleRegister() {
        String fullName = fullNameField.getText().trim();
        String username = usernameField.getText().trim();
        String password = passwordField.getText();
        String confirm = confirmPasswordField.getText();

        if (fullName.isEmpty() || username.isEmpty() || password.isEmpty()) {
            showMessage("Please fill in all fields.", true);
            return;
        }
        if (!password.equals(confirm)) {
            showMessage("Passwords do not match.", true);
            return;
        }
        if (password.length() < 4) {
            showMessage("Password must be at least 4 characters.", true);
            return;
        }

        boolean success = service.register(fullName, username, password);
        if (success) {
            showMessage("Account created! You can now log in.", false);
        } else {
            showMessage("That username is already taken.", true);
        }
    }

    @FXML
    public void goToLogin() {
        Main.switchScene("login");
    }

    private void showMessage(String message, boolean isError) {
        messageLabel.setText(message);
        messageLabel.getStyleClass().removeAll("success-text", "error-text");
        messageLabel.getStyleClass().add(isError ? "error-text" : "success-text");
        messageLabel.setVisible(true);
    }
}
