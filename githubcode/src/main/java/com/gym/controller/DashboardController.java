package com.gym.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.geometry.Insets;
import javafx.scene.layout.VBox;
import javafx.scene.layout.BorderPane;
import javafx.scene.Scene;
import javafx.stage.Stage;
import com.gym.dao.*;

public class DashboardController {
    
    @FXML private Label totalMembersLabel;
    @FXML private Label totalTrainersLabel;
    @FXML private Label todayAttendanceLabel;
    @FXML private Label equipmentIssuesLabel;
    @FXML private VBox menuVBox;
    @FXML private BorderPane mainBorderPane;
    @FXML private Label roleNameLabel;
    @FXML private Label roleDescLabel;
    
    private String currentRole = "Admin"; // Default
    
    private MemberDAO memberDAO;
    private TrainerDAO trainerDAO;
    private AttendanceDAO attendanceDAO;
    private EquipmentDAO equipmentDAO;
    
    @FXML
    public void initialize() {
        memberDAO = new MemberDAO();
        trainerDAO = new TrainerDAO();
        attendanceDAO = new AttendanceDAO();
        equipmentDAO = new EquipmentDAO();
        
        loadKPIs();
    }
    
    public void setRole(String role) {
        this.currentRole = role;
        roleNameLabel.setText(role.toUpperCase());
        roleDescLabel.setText(role.equals("Admin") ? "Administrator" : "Gym Instructor");
        
        setupMenu();
    }
    
    private void loadKPIs() {
        // Update KPI cards with data from database
        totalMembersLabel.setText(String.valueOf(memberDAO.getTotalMembers()));
        totalTrainersLabel.setText(String.valueOf(trainerDAO.getTotalTrainers()));
        todayAttendanceLabel.setText(String.valueOf(attendanceDAO.getTodayAttendance()));
        equipmentIssuesLabel.setText(String.valueOf(equipmentDAO.getMaintenanceCount()));
    }
    
    private void setupMenu() {
        // Create menu items
        Button membersBtn = createMenuButton("Members", "/fxml/Members.fxml");
        Button trainersBtn = createMenuButton("Trainers", "/fxml/Trainers.fxml");
        Button attendanceBtn = createMenuButton("Attendance", "/fxml/Attendance.fxml");
        Button paymentsBtn = createMenuButton("Payments", "/fxml/Payments.fxml");
        Button equipmentBtn = createMenuButton("Equipment", "/fxml/Equipment.fxml");
        Button logoutBtn = createMenuButton("Logout", null);
        
        logoutBtn.setOnAction(e -> logout());
        
        menuVBox.getChildren().addAll(
            createSpacer(),
            membersBtn
        );
        
        // Hide trainers menu for trainers
        if (currentRole.equals("Admin")) {
            menuVBox.getChildren().add(trainersBtn);
        }
        
        menuVBox.getChildren().addAll(
            attendanceBtn, paymentsBtn, equipmentBtn,
            createSpacer(),
            logoutBtn
        );
    }
    
    private Button createMenuButton(String text, String fxmlPath) {
        Button btn = new Button(text);
        btn.setPrefWidth(200);
        btn.setPrefHeight(40);
        btn.setStyle("-fx-font-size: 14; -fx-padding: 10;");
        
        if (fxmlPath != null) {
            btn.setOnAction(e -> loadScene(fxmlPath));
        }
        
        return btn;
    }
    
    private Separator createSpacer() {
        return new Separator();
    }
    
    private void loadScene(String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent parent = loader.load();
            mainBorderPane.setCenter(parent);
        } catch (Exception e) {
            System.err.println("Error loading scene: " + e.getMessage());
        }
    }
    
    private void logout() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Login.fxml"));
            Parent root = loader.load();
            
            Stage stage = (Stage) menuVBox.getScene().getWindow();
            Scene scene = new Scene(root, 800, 600);
            scene.getStylesheets().add(getClass().getResource("/css/style.css").toExternalForm());
            
            stage.setScene(scene);
            stage.setTitle("Gym Management System - Login");
        } catch (Exception e) {
            System.err.println("Error logging out: " + e.getMessage());
        }
    }
}
