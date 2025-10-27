package com.electricengineering.controllers;

import com.electricengineering.Database;
import com.electricengineering.utils.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

public class OhmController {
    @FXML private TextField voltageField;
    @FXML private TextField currentField;
    @FXML private Label resultLabel;

    @FXML
    private void calculateResistance() {
        try {
            double voltage = Double.parseDouble(voltageField.getText());
            double current = Double.parseDouble(currentField.getText());
            double resistance = voltage / current;
            resultLabel.setText("Сопротивление (R): " + String.format("%.2f", resistance) + " Ом");
        } catch (NumberFormatException e) {
            resultLabel.setText("Ошибка: введите корректные числа");
        }
    }

    @FXML
    private void saveCalculation() {
        String input = "V=" + voltageField.getText() + ",I=" + currentField.getText();
        String result = resultLabel.getText();
        Database.saveCalculation(SceneManager.getCurrentUser().getId(), "Ohm", input, result);
    }

    @FXML
    private void backToMain() {
        SceneManager.switchScene("/views/main.fxml");
    }
}