package com.electricengineering.controllers;

import com.electricengineering.Database;
import com.electricengineering.models.User;
import com.electricengineering.utils.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;

    @FXML
    private void handleLogin() {
        User user = Database.login(usernameField.getText(), passwordField.getText());
        if (user != null) {
            SceneManager.setCurrentUser(user);
            SceneManager.switchScene("/views/main.fxml");
        } else {
            showAlert("Неверные учетные данные");
        }
    }

    @FXML
    private void switchToRegister() {
        SceneManager.switchScene("/views/register.fxml");
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.showAndWait();
    }
}