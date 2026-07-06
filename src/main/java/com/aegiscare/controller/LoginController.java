package com.aegiscare.controller;

import com.aegiscare.Main;
import com.aegiscare.service.HospitalService;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private final HospitalService service = HospitalService.getInstance();

    @FXML
    public void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Please enter both username and password.");
            return;
        }

        if (service.login(username, password)) {
            Main.switchScene("dashboard");
        } else {
            showError("Invalid username or password.");
        }
    }

    @FXML
    public void goToRegister() {
        Main.switchScene("register");
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
    }
}
