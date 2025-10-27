package com.electricengineering.utils;

import com.electricengineering.models.User;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneManager {
    private static Stage stage;
    private static User currentUser;

    public static void setStage(Stage primaryStage) {
        stage = primaryStage;
    }

    public static void switchScene(String fxmlPath) {
        if (stage == null) {
            System.err.println("Stage is null, cannot switch scene!");
            return;
        }
        try {
            System.out.println("Loading scene from: " + fxmlPath);
            FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource(fxmlPath));
            Scene scene = new Scene(loader.load());
            scene.getStylesheets().add(SceneManager.class.getResource("/styles.css").toExternalForm());
            stage.setScene(scene);
            stage.show();
            System.out.println("Scene switched successfully to: " + fxmlPath);
        } catch (IOException e) {
            System.err.println("Failed to load scene from " + fxmlPath + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }
}