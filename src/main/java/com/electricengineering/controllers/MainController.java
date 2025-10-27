package com.electricengineering.controllers;

import com.electricengineering.utils.SceneManager;
import javafx.fxml.FXML;

public class MainController {
    @FXML
    private void openOhmsLaw() {
        SceneManager.switchScene("/views/ohm.fxml");
    }

    @FXML
    private void openVoltageDivider() {
        SceneManager.switchScene("/views/divider.fxml");
    }

    @FXML
    private void openHistory() {
        System.out.println("Attempting to open history.fxml");
        SceneManager.switchScene("/views/history.fxml");
    }

    @FXML
    private void handleLogout() {
        SceneManager.setCurrentUser(null);
        SceneManager.switchScene("/views/login.fxml");
    }
}