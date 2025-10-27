package com.electricengineering.models;

import java.sql.Timestamp;

public class Calculation {
    private int id;
    private int userId;
    private String username; // Для ADMIN
    private String calculationType;
    private String input;
    private String result;
    private Timestamp timestamp;

    // Конструктор
    public Calculation(int id, int userId, String username, String calculationType, String input, String result, Timestamp timestamp) {
        this.id = id;
        this.userId = userId;
        this.username = username;
        this.calculationType = calculationType;
        this.input = input;
        this.result = result;
        this.timestamp = timestamp;
    }

    // Геттеры
    public int getId() { return id; }
    public int getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getCalculationType() { return calculationType; }
    public String getInput() { return input; }
    public String getResult() { return result; }
    public Timestamp getTimestamp() { return timestamp; }
}