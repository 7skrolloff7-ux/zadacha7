package com.electricengineering.controllers;

import com.electricengineering.Database;
import com.electricengineering.utils.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

public class DividerController {
    @FXML private TextField inputVoltageField;
    @FXML private TextField resistance1Field;
    @FXML private TextField resistance2Field;
    @FXML private Label resultLabel;

    @FXML
    private void calculateVoltage() {
        try {
            double vin = Double.parseDouble(inputVoltageField.getText());
            double r1 = Double.parseDouble(resistance1Field.getText());
            double r2 = Double.parseDouble(resistance2Field.getText());
            double vout = vin * (r2 / (r1 + r2));
            resultLabel.setText("Выходное Напряжение (Vout): " + String.format("%.2f", vout) + " В");
        } catch (NumberFormatException e) {
            resultLabel.setText("Ошибка: введите корректные числа");
        }
    }

    @FXML
    private void saveCalculation() {
        String input = "Vin=" + inputVoltageField.getText() + ",R1=" + resistance1Field.getText() + ",R2=" + resistance2Field.getText();
        String result = resultLabel.getText();
        Database.saveCalculation(SceneManager.getCurrentUser().getId(), "Voltage Divider", input, result);
    }

    @FXML
    private void backToMain() {
        SceneManager.switchScene("/views/main.fxml");
    }
}