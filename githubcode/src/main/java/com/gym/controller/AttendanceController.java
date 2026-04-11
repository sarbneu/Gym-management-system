package com.gym.controller;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import com.gym.model.Attendance;
import com.gym.dao.AttendanceDAO;
import com.gym.dao.MemberDAO;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class AttendanceController {
    
    @FXML private DatePicker attendanceDatePicker;
    @FXML private ComboBox<String> memberComboBox;
    @FXML private RadioButton presentRadio;
    @FXML private RadioButton absentRadio;
    @FXML private TextField checkInTimeField;
    @FXML private TextField checkOutTimeField;
    @FXML private Label todayCountLabel;
    @FXML private Label thisWeekLabel;
    @FXML private Label thisMonthLabel;
    
    @FXML private TableView<Attendance> attendanceTable;
    @FXML private TableColumn<Attendance, String> colDate;
    @FXML private TableColumn<Attendance, String> colMember;
    @FXML private TableColumn<Attendance, String> colCheckIn;
    @FXML private TableColumn<Attendance, String> colCheckOut;
    @FXML private TableColumn<Attendance, String> colStatus;
    
    private AttendanceDAO attendanceDAO;
    private MemberDAO memberDAO;
    private ObservableList<Attendance> attendanceList;
    
    @FXML
    public void initialize() {
        attendanceDAO = new AttendanceDAO();
        memberDAO = new MemberDAO();
        
        setupTable();
        setupRadioButtons();
        loadMembers();
        loadAttendance();
        attendanceDatePicker.setValue(LocalDate.now());
    }
    
    private void setupTable() {
        colDate.setCellValueFactory(new PropertyValueFactory<>("attendanceDate"));
        colMember.setCellValueFactory(new PropertyValueFactory<>("memberID"));
        colCheckIn.setCellValueFactory(new PropertyValueFactory<>("checkInTime"));
        colCheckOut.setCellValueFactory(new PropertyValueFactory<>("checkOutTime"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        attendanceTable.setOnMouseClicked(event -> selectAttendance());
    }
    
    private void setupRadioButtons() {
        ToggleGroup group = new ToggleGroup();
        presentRadio.setToggleGroup(group);
        absentRadio.setToggleGroup(group);
        presentRadio.setSelected(true);
    }
    
    private void loadMembers() {
        ObservableList<String> memberIDs = FXCollections.observableArrayList();
        memberDAO.getAllMembers().forEach(m -> memberIDs.add(m.getMemberID()));
        memberComboBox.setItems(memberIDs);
    }
    
    private void loadAttendance() {
        attendanceList = FXCollections.observableArrayList(attendanceDAO.getAllAttendance());
        attendanceTable.setItems(attendanceList);
        updateStats();
    }
    
    private void updateStats() {
        todayCountLabel.setText(String.valueOf(attendanceDAO.getTodayAttendance()));
        // You can add week and month queries to DAO if needed
        thisWeekLabel.setText("--");
        thisMonthLabel.setText("--");
    }
    
    private void selectAttendance() {
        Attendance selected = attendanceTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            attendanceDatePicker.setValue(selected.getAttendanceDate());
            memberComboBox.setValue(selected.getMemberID());
            if (selected.getCheckInTime() != null) {
                checkInTimeField.setText(selected.getCheckInTime().toString());
            }
            if (selected.getCheckOutTime() != null) {
                checkOutTimeField.setText(selected.getCheckOutTime().toString());
            }
            if ("Present".equals(selected.getStatus())) {
                presentRadio.setSelected(true);
            } else {
                absentRadio.setSelected(true);
            }
        }
    }
    
    @FXML
    public void handleMarkAttendance() {
        if (validateFields()) {
            String attendanceID = "ATT" + (System.currentTimeMillis() % 10000);
            String memberID = memberComboBox.getValue();
            LocalDate date = attendanceDatePicker.getValue();
            
            LocalTime checkInTime = null;
            if (!checkInTimeField.getText().isEmpty() && presentRadio.isSelected()) {
                try {
                    checkInTime = LocalTime.parse(checkInTimeField.getText());
                } catch (Exception e) {
                    checkInTime = LocalTime.now();
                }
            }
            
            LocalTime checkOutTime = null;
            if (!checkOutTimeField.getText().isEmpty()) {
                try {
                    checkOutTime = LocalTime.parse(checkOutTimeField.getText());
                } catch (Exception e) {
                    checkOutTime = null;
                }
            }
            
            String status = presentRadio.isSelected() ? "Present" : "Absent";
            
            Attendance attendance = new Attendance(attendanceID, memberID, date, checkInTime, checkOutTime, status);
            
            if (attendanceDAO.addAttendance(attendance)) {
                showAlert("Success", "Attendance marked successfully!");
                clearFields();
                loadAttendance();
            } else {
                showAlert("Error", "Failed to mark attendance");
            }
        }
    }
    
    @FXML
    public void handleClear() {
        clearFields();
    }
    
    private void clearFields() {
        attendanceDatePicker.setValue(LocalDate.now());
        memberComboBox.setValue(null);
        checkInTimeField.clear();
        checkOutTimeField.clear();
        presentRadio.setSelected(true);
        attendanceTable.getSelectionModel().clearSelection();
    }
    
    private boolean validateFields() {
        if (memberComboBox.getValue() == null || attendanceDatePicker.getValue() == null) {
            showAlert("Validation Error", "Please select member and date");
            return false;
        }
        if (presentRadio.isSelected() && checkInTimeField.getText().isEmpty()) {
            showAlert("Validation Error", "Please enter check-in time for Present status");
            return false;
        }
        return true;
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
