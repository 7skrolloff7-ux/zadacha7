package com.electricengineering.controllers;

import com.electricengineering.Database;
import com.electricengineering.models.Calculation;
import com.electricengineering.utils.SceneManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;

import java.util.List;

public class HistoryController {
    @FXML
    private ListView<String> historyListView;

    @FXML
    public void initialize() {
        if (SceneManager.getCurrentUser() == null) {
            System.err.println("No current user set in HistoryController");
            return;
        }
        int userId = SceneManager.getCurrentUser().getId();
        String role = SceneManager.getCurrentUser().getRole();
        List<Calculation> history = Database.getHistory(userId, role);
        ObservableList<String> items = FXCollections.observableArrayList();
        for (Calculation calc : history) {
            if (calc != null) {
                items.add(calc.getCalculationType() + ": " + calc.getResult() + " (в " + calc.getTimestamp() + ")");
            }
        }
        historyListView.setItems(items);
        System.out.println("History list size in controller: " + items.size());
    }

    @FXML
    private void backToMain() {
        SceneManager.switchScene("/views/main.fxml");
    }
}