package com.gym.controller;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import com.gym.model.Trainer;
import com.gym.dao.TrainerDAO;

public class TrainerController {
    
    @FXML private TextField trainerIDField;
    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private TextField specializationField;
    @FXML private Spinner<Integer> experienceSpinner;
    @FXML private TextField availabilityField;
    
    @FXML private TableView<Trainer> trainerTable;
    @FXML private TableColumn<Trainer, String> colID;
    @FXML private TableColumn<Trainer, String> colName;
    @FXML private TableColumn<Trainer, String> colSpec;
    @FXML private TableColumn<Trainer, String> colPhone;
    @FXML private TableColumn<Trainer, Integer> colExp;
    @FXML private TableColumn<Trainer, String> colAvail;
    
    private TrainerDAO trainerDAO;
    private ObservableList<Trainer> trainerList;
    
    @FXML
    public void initialize() {
        trainerDAO = new TrainerDAO();
        setupTable();
        setupSpinner();
        loadTrainers();
    }
    
    private void setupTable() {
        colID.setCellValueFactory(new PropertyValueFactory<>("trainerID"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colSpec.setCellValueFactory(new PropertyValueFactory<>("specialization"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));
        colExp.setCellValueFactory(new PropertyValueFactory<>("experience"));
        colAvail.setCellValueFactory(new PropertyValueFactory<>("availability"));
        
        trainerTable.setOnMouseClicked(event -> selectTrainer());
    }
    
    private void setupSpinner() {
        SpinnerValueFactory<Integer> valueFactory = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 50, 0);
        experienceSpinner.setValueFactory(valueFactory);
    }
    
    private void loadTrainers() {
        trainerList = FXCollections.observableArrayList(trainerDAO.getAllTrainers());
        trainerTable.setItems(trainerList);
    }
    
    private void selectTrainer() {
        Trainer selected = trainerTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            trainerIDField.setText(selected.getTrainerID());
            nameField.setText(selected.getName());
            emailField.setText(selected.getEmail());
            phoneField.setText(selected.getPhone());
            specializationField.setText(selected.getSpecialization());
            experienceSpinner.getValueFactory().setValue(selected.getExperience());
            availabilityField.setText(selected.getAvailability());
        }
    }
    
    @FXML
    public void handleAdd() {
        if (validateFields()) {
            Trainer newTrainer = new Trainer(
                "T" + (System.currentTimeMillis() % 1000),
                nameField.getText(),
                emailField.getText(),
                phoneField.getText(),
                specializationField.getText(),
                experienceSpinner.getValue(),
                availabilityField.getText()
            );
            
            if (trainerDAO.addTrainer(newTrainer)) {
                showAlert("Success", "Trainer added successfully!");
                clearFields();
                loadTrainers();
            } else {
                showAlert("Error", "Failed to add trainer");
            }
        }
    }
    
    @FXML
    public void handleUpdate() {
        if (validateFields()) {
            Trainer trainer = new Trainer(
                trainerIDField.getText(),
                nameField.getText(),
                emailField.getText(),
                phoneField.getText(),
                specializationField.getText(),
                experienceSpinner.getValue(),
                availabilityField.getText()
            );
            
            if (trainerDAO.updateTrainer(trainer)) {
                showAlert("Success", "Trainer updated successfully!");
                clearFields();
                loadTrainers();
            } else {
                showAlert("Error", "Failed to update trainer");
            }
        }
    }
    
    @FXML
    public void handleDelete() {
        Trainer selected = trainerTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (trainerDAO.deleteTrainer(selected.getTrainerID())) {
                showAlert("Success", "Trainer deleted successfully!");
                clearFields();
                loadTrainers();
            } else {
                showAlert("Error", "Failed to delete trainer");
            }
        }
    }
    
    @FXML
    public void handleClear() {
        clearFields();
    }
    
    private void clearFields() {
        trainerIDField.clear();
        nameField.clear();
        emailField.clear();
        phoneField.clear();
        specializationField.clear();
        experienceSpinner.getValueFactory().setValue(0);
        availabilityField.clear();
        trainerTable.getSelectionModel().clearSelection();
    }
    
    private boolean validateFields() {
        if (nameField.getText().isEmpty() || phoneField.getText().isEmpty() || 
            specializationField.getText().isEmpty() || availabilityField.getText().isEmpty()) {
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
