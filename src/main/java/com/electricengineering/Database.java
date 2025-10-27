package com.electricengineering;

import com.electricengineering.models.User;
import com.electricengineering.models.Calculation;
import com.electricengineering.utils.BcryptUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Database {
    private static Connection connection;

    public static void init() {
        try {
            String baseUrl = "jdbc:mysql://localhost:3306/?user=root&password=Belka2025";
            Connection tempConn = DriverManager.getConnection(baseUrl);
            try (Statement stmt = tempConn.createStatement()) {
                stmt.execute("CREATE DATABASE IF NOT EXISTS engineering_calculator");
            }
            String url = "jdbc:mysql://localhost:3306/engineering_calculator?user=root&password=Belka2025";
            connection = DriverManager.getConnection(url);
            createTables();
            System.out.println("Database connection established at " + new java.util.Date());
        } catch (SQLException e) {
            System.err.println("Database connection failed at " + new java.util.Date() + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void createTables() throws SQLException {
        if (connection == null) throw new SQLException("Database connection is null");
        String usersTable = "CREATE TABLE IF NOT EXISTS users (id INT AUTO_INCREMENT PRIMARY KEY, username VARCHAR(50) UNIQUE, password VARCHAR(255), role ENUM('USER', 'ADMIN') DEFAULT 'USER')";
        String historyTable = "CREATE TABLE IF NOT EXISTS history (id INT AUTO_INCREMENT PRIMARY KEY, user_id INT, calculation_type VARCHAR(50), input TEXT, result TEXT, timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY (user_id) REFERENCES users(id))";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(usersTable);
            stmt.execute(historyTable);
            System.out.println("Tables created or already exist.");
        }
    }

    public static boolean register(String username, String password, String role) {
        if (connection == null) { System.err.println("Database connection is null"); return false; }
        String hashedPassword = BcryptUtil.hashPassword(password);
        String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, hashedPassword);
            pstmt.setString(3, role.toUpperCase());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Registration failed: " + e.getMessage());
            return false;
        }
    }

    public static User login(String username, String password) {
        if (connection == null) { System.err.println("Database connection is null"); return null; }
        String sql = "SELECT id, username, password, role FROM users WHERE username = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next() && BcryptUtil.checkPassword(password, rs.getString("password"))) {
                return new User(rs.getInt("id"), rs.getString("username"), rs.getString("role"));
            }
        } catch (SQLException e) {
            System.err.println("Login failed: " + e.getMessage());
        }
        return null;
    }

    public static void saveCalculation(int userId, String type, String input, String result) {
        if (connection == null) { System.err.println("Database connection is null"); return; }
        String sql = "INSERT INTO history (user_id, calculation_type, input, result) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setString(2, type);
            pstmt.setString(3, input);
            pstmt.setString(4, result);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Save calculation failed: " + e.getMessage());
        }
    }

    public static List<Calculation> getHistory(int userId, String role) {
        List<Calculation> history = new ArrayList<>();
        if (connection == null) { System.err.println("Database connection is null"); return history; }
        String sql = role.equals("ADMIN") ?
                "SELECT h.*, u.username FROM history h JOIN users u ON h.user_id = u.id ORDER BY h.timestamp DESC" :
                "SELECT * FROM history WHERE user_id = ? ORDER BY timestamp DESC";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            if (!role.equals("ADMIN")) pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                String username = role.equals("ADMIN") ? rs.getString("username") : null;
                history.add(new Calculation(
                        rs.getInt("id"),
                        rs.getInt("user_id"),
                        username,
                        rs.getString("calculation_type"),
                        rs.getString("input"),
                        rs.getString("result"),
                        rs.getTimestamp("timestamp")
                ));
            }
            System.out.println("Fetched history size: " + history.size());
        } catch (SQLException e) {
            System.err.println("Get history failed: " + e.getMessage());
        }
        return history;
    }
}