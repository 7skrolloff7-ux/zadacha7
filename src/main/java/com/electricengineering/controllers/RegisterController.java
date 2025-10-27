package com.electricengineering.controllers;

import com.electricengineering.Database;
import com.electricengineering.utils.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class RegisterController {
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private TextField roleField;

    @FXML
    private void handleRegister() {
        if (Database.register(usernameField.getText(), passwordField.getText(), roleField.getText())) {
            SceneManager.switchScene("/views/login.fxml");
        } else {
            showAlert("Регистрация не удалась. Попробуйте другое имя пользователя.");
        }
    }

    @FXML
    private void backToLogin() {
        SceneManager.switchScene("/views/login.fxml");
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.showAndWait();
    }
}