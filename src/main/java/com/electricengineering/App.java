package com.electricengineering;

import com.electricengineering.utils.SceneManager;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            // Инициализация SceneManager и загрузка первой сцены
            SceneManager.setStage(primaryStage);
            SceneManager.switchScene("/views/login.fxml");

            // Установка заголовка окна
            primaryStage.setTitle("Инженерный Калькулятор");

            // Отображение окна
            primaryStage.show();

            // Инициализация базы данных
            Database.init();
        } catch (Exception e) {
            System.err.println("Error in App.start at " + new java.util.Date() + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}