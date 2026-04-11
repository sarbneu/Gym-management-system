package com.gym.controller;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import com.gym.model.Member;
import com.gym.dao.MemberDAO;
import java.time.LocalDate;

public class MemberController {
    
    @FXML private TextField memberIDField;
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private DatePicker joinDatePicker;
    @FXML private ComboBox<String> statusBox;
    @FXML private ComboBox<String> planBox;
    @FXML private TextField addressField;
    @FXML private TextField searchField;
    
    @FXML private TableView<Member> memberTable;
    @FXML private TableColumn<Member, String> colID;
    @FXML private TableColumn<Member, String> colName;
    @FXML private TableColumn<Member, String> colEmail;
    @FXML private TableColumn<Member, String> colPhone;
    @FXML private TableColumn<Member, String> colPlan;
    @FXML private TableColumn<Member, String> colStatus;
    
    private MemberDAO memberDAO;
    private ObservableList<Member> memberList;
    
    @FXML
    public void initialize() {
        memberDAO = new MemberDAO();
        setupTable();
        setupComboBoxes();
        loadMembers();
        setupSearch();
    }
    
    private void setupTable() {
        colID.setCellValueFactory(new PropertyValueFactory<>("memberID"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colPlan.setCellValueFactory(new PropertyValueFactory<>("membershipType"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        memberTable.setOnMouseClicked(event -> selectMember());
    }
    
    private void setupComboBoxes() {
        statusBox.getItems().addAll("Active", "Inactive");
        planBox.getItems().addAll("Monthly", "Quarterly", "Yearly");
        statusBox.setValue("Active");
        planBox.setValue("Monthly");
    }
    
    private void loadMembers() {
        memberList = FXCollections.observableArrayList(memberDAO.getAllMembers());
        memberTable.setItems(memberList);
    }
    
    private void setupSearch() {
        searchField.textProperty().addListener((obs, oldVal, newVal) -> filterMembers(newVal));
    }
    
    private void filterMembers(String searchText) {
        if (searchText == null || searchText.isEmpty()) {
            memberTable.setItems(memberList);
        } else {
            ObservableList<Member> filteredList = FXCollections.observableArrayList();
            for (Member m : memberList) {
                if (m.getMemberID().toLowerCase().contains(searchText.toLowerCase()) ||
                    m.getName().toLowerCase().contains(searchText.toLowerCase())) {
                    filteredList.add(m);
                }
            }
            memberTable.setItems(filteredList);
        }
    }
    
    private void selectMember() {
        Member selected = memberTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            memberIDField.setText(selected.getMemberID());
            nameField.setText(selected.getName());
            emailField.setText(selected.getEmail());
            phoneField.setText(selected.getPhone());
            joinDatePicker.setValue(selected.getJoinDate());
            statusBox.setValue(selected.getStatus());
            planBox.setValue(selected.getMembershipType());
            addressField.setText(selected.getAddress());
        }
    }
    
    @FXML
    public void handleAdd() {
        if (validateFields()) {
            Member newMember = new Member(
                "M" + (System.currentTimeMillis() % 1000),
                nameField.getText(),
                emailField.getText(),
                phoneField.getText(),
                joinDatePicker.getValue(),
                statusBox.getValue(),
                planBox.getValue(),
                addressField.getText()
            );
            
            if (memberDAO.addMember(newMember)) {
                showAlert("Success", "Member added successfully!");
                clearFields();
                loadMembers();
            } else {
                showAlert("Error", "Failed to add member");
            }
        }
    }
    
    @FXML
    public void handleUpdate() {
        if (validateFields()) {
            Member member = new Member(
                memberIDField.getText(),
                nameField.getText(),
                emailField.getText(),
                phoneField.getText(),
                joinDatePicker.getValue(),
                statusBox.getValue(),
                planBox.getValue(),
                addressField.getText()
            );
            
            if (memberDAO.updateMember(member)) {
                showAlert("Success", "Member updated successfully!");
                clearFields();
                loadMembers();
            } else {
                showAlert("Error", "Failed to update member");
            }
        }
    }
    
    @FXML
    public void handleDelete() {
        Member selected = memberTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (memberDAO.deleteMember(selected.getMemberID())) {
                showAlert("Success", "Member deleted successfully!");
                clearFields();
                loadMembers();
            } else {
                showAlert("Error", "Failed to delete member");
            }
        }
    }
    
    @FXML
    public void handleClear() {
        clearFields();
    }
    
    private void clearFields() {
        memberIDField.clear();
        nameField.clear();
        emailField.clear();
        phoneField.clear();
        joinDatePicker.setValue(LocalDate.now());
        statusBox.setValue("Active");
        planBox.setValue("Monthly");
        addressField.clear();
        memberTable.getSelectionModel().clearSelection();
    }
    
    private boolean validateFields() {
        if (nameField.getText().isEmpty() || emailField.getText().isEmpty() || 
            phoneField.getText().isEmpty() || joinDatePicker.getValue() == null) {
            showAlert("Validation Error", "Please fill all fields");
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
