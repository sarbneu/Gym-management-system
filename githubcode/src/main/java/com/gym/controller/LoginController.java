package com.gym.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import com.gym.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginController {
    
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private ComboBox<String> roleBox;
    @FXML private Label errorLabel;
    @FXML private Button loginBtn;
    
    @FXML
    public void initialize() {
        roleBox.getItems().addAll("Admin", "Trainer");
        roleBox.setValue("Admin");
    }
    
    @FXML
    public void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String role = roleBox.getValue();
        
        if (username.isEmpty() || password.isEmpty()) {
            showError("Please fill in all fields");
            shakeButton();
            return;
        }
        
        // Validate credentials against database
        if (validateCredentials(username, password, role)) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Dashboard.fxml"));
                Parent root = loader.load();
                
                // Get controller and set role
                DashboardController dashboardController = loader.getController();
                dashboardController.setRole(role);
                
                Stage stage = (Stage) loginBtn.getScene().getWindow();
                Scene scene = new Scene(root, 1200, 700);
                scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
                
                stage.setScene(scene);
                stage.setTitle("Gym Management System - Dashboard");
            } catch (Exception e) {
                showError("Error loading dashboard: " + e.getMessage());
            }
        } else {
            showError("Invalid username or password");
            shakeButton();
        }
    }
    
    private boolean validateCredentials(String username, String password, String role) {
        String sql = "SELECT * FROM users WHERE username=? AND password=? AND role=?";
        try (Connection conn = DatabaseConnection.getInstance().getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, role);
            
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.err.println("Authentication error: " + e.getMessage());
            return false;
        }
    }
    
    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setStyle("-fx-text-fill: red;");
    }
    
    private void shakeButton() {
        // Simple shake animation
        double originalX = loginBtn.getTranslateX();
        for (int i = 0; i < 4; i++) {
            loginBtn.setTranslateX(originalX + (i % 2 == 0 ? -10 : 10));
            try { Thread.sleep(100); } catch (InterruptedException e) { }
        }
        loginBtn.setTranslateX(originalX);
    }
    
    @FXML
    public void handleExit() {
        System.exit(0);
    }
}
