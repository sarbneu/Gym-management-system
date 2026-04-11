package com.gym.controller;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import com.gym.model.Equipment;
import com.gym.dao.EquipmentDAO;
import java.time.LocalDate;

public class EquipmentController {
    
    @FXML private TextField equipmentIDField;
    @FXML private TextField nameField;
    @FXML private TextField categoryField;
    @FXML private ComboBox<String> statusBox;
    @FXML private DatePicker maintDatePicker;
    @FXML private Spinner<Double> costSpinner;
    @FXML private DatePicker purchaseDatePicker;
    @FXML private Label workingLabel;
    @FXML private Label maintenanceLabel;
    @FXML private Label outOfOrderLabel;
    
    @FXML private TableView<Equipment> equipmentTable;
    @FXML private TableColumn<Equipment, String> colID;
    @FXML private TableColumn<Equipment, String> colName;
    @FXML private TableColumn<Equipment, String> colCategory;
    @FXML private TableColumn<Equipment, String> colStatus;
    @FXML private TableColumn<Equipment, LocalDate> colMaint;
    @FXML private TableColumn<Equipment, Double> colCost;
    
    private EquipmentDAO equipmentDAO;
    private ObservableList<Equipment> equipmentList;
    
    @FXML
    public void initialize() {
        equipmentDAO = new EquipmentDAO();
        
        setupTable();
        setupComboBoxes();
        setupSpinner();
        loadEquipment();
    }
    
    private void setupTable() {
        colID.setCellValueFactory(new PropertyValueFactory<>("equipmentID"));
        colName.setCellValueFactory(new PropertyValueFactory<>("equipmentName"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colMaint.setCellValueFactory(new PropertyValueFactory<>("lastMaintDate"));
        colCost.setCellValueFactory(new PropertyValueFactory<>("cost"));
        
        equipmentTable.setOnMouseClicked(event -> selectEquipment());
    }
    
    private void setupComboBoxes() {
        statusBox.getItems().addAll("Working", "Maintenance", "Out of Order");
        statusBox.setValue("Working");
    }
    
    private void setupSpinner() {
        SpinnerValueFactory<Double> valueFactory = new SpinnerValueFactory.DoubleSpinnerValueFactory(0, 100000, 0, 100);
        costSpinner.setValueFactory(valueFactory);
    }
    
    private void loadEquipment() {
        equipmentList = FXCollections.observableArrayList(equipmentDAO.getAllEquipment());
        equipmentTable.setItems(equipmentList);
        updateStats();
    }
    
    private void updateStats() {
        int maintenance = equipmentDAO.getMaintenanceCount();
        maintenanceLabel.setText(String.valueOf(maintenance));
        
        long working = equipmentList.stream().filter(e -> "Working".equals(e.getStatus())).count();
        workingLabel.setText(String.valueOf(working));
        
        long outOfOrder = equipmentList.stream().filter(e -> "Out of Order".equals(e.getStatus())).count();
        outOfOrderLabel.setText(String.valueOf(outOfOrder));
    }
    
    private void selectEquipment() {
        Equipment selected = equipmentTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            equipmentIDField.setText(selected.getEquipmentID());
            nameField.setText(selected.getEquipmentName());
            categoryField.setText(selected.getCategory());
            statusBox.setValue(selected.getStatus());
            if (selected.getLastMaintDate() != null) {
                maintDatePicker.setValue(selected.getLastMaintDate());
            }
            costSpinner.getValueFactory().setValue(selected.getCost());
            if (selected.getPurchaseDate() != null) {
                purchaseDatePicker.setValue(selected.getPurchaseDate());
            }
        }
    }
    
    @FXML
    public void handleAdd() {
        if (validateFields()) {
            Equipment newEquipment = new Equipment(
                "E" + (System.currentTimeMillis() % 1000),
                nameField.getText(),
                categoryField.getText(),
                statusBox.getValue(),
                maintDatePicker.getValue(),
                costSpinner.getValue(),
                purchaseDatePicker.getValue()
            );
            
            if (equipmentDAO.addEquipment(newEquipment)) {
                showAlert("Success", "Equipment added successfully!");
                clearFields();
                loadEquipment();
            } else {
                showAlert("Error", "Failed to add equipment");
            }
        }
    }
    
    @FXML
    public void handleUpdate() {
        if (validateFields()) {
            Equipment equipment = new Equipment(
                equipmentIDField.getText(),
                nameField.getText(),
                categoryField.getText(),
                statusBox.getValue(),
                maintDatePicker.getValue(),
                costSpinner.getValue(),
                purchaseDatePicker.getValue()
            );
            
            if (equipmentDAO.updateEquipment(equipment)) {
                showAlert("Success", "Equipment updated successfully!");
                clearFields();
                loadEquipment();
            } else {
                showAlert("Error", "Failed to update equipment");
            }
        }
    }
    
    @FXML
    public void handleClear() {
        clearFields();
    }
    
    private void clearFields() {
        equipmentIDField.clear();
        nameField.clear();
        categoryField.clear();
        statusBox.setValue("Working");
        maintDatePicker.setValue(LocalDate.now());
        costSpinner.getValueFactory().setValue(0.0);
        purchaseDatePicker.setValue(LocalDate.now());
        equipmentTable.getSelectionModel().clearSelection();
    }
    
    private boolean validateFields() {
        if (nameField.getText().isEmpty() || categoryField.getText().isEmpty()) {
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
