package com.gym.controller;

import javafx.fxml.FXML;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import com.gym.model.Payment;
import com.gym.dao.PaymentDAO;
import com.gym.dao.MemberDAO;
import java.time.LocalDate;

public class PaymentController {
    
    @FXML private ComboBox<String> memberComboBox;
    @FXML private Spinner<Double> amountSpinner;
    @FXML private DatePicker paymentDatePicker;
    @FXML private ComboBox<String> methodBox;
    @FXML private ComboBox<String> statusBox;
    @FXML private TextField receiptNoField;
    @FXML private Label totalRevenueLabel;
    @FXML private Label paidPaymentsLabel;
    @FXML private Label pendingPaymentsLabel;
    
    @FXML private TableView<Payment> paymentTable;
    @FXML private TableColumn<Payment, String> colReceipt;
    @FXML private TableColumn<Payment, String> colMember;
    @FXML private TableColumn<Payment, Double> colAmount;
    @FXML private TableColumn<Payment, String> colDate;
    @FXML private TableColumn<Payment, String> colMethod;
    @FXML private TableColumn<Payment, String> colStatus;
    
    private PaymentDAO paymentDAO;
    private MemberDAO memberDAO;
    private ObservableList<Payment> paymentList;
    private int paymentCounter = 0;
    
    @FXML
    public void initialize() {
        paymentDAO = new PaymentDAO();
        memberDAO = new MemberDAO();
        
        setupTable();
        setupComboBoxes();
        setupSpinner();
        loadMembers();
        loadPayments();
        paymentDatePicker.setValue(LocalDate.now());
    }
    
    private void setupTable() {
        colReceipt.setCellValueFactory(new PropertyValueFactory<>("receiptNo"));
        colMember.setCellValueFactory(new PropertyValueFactory<>("memberID"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("paymentDate"));
        colMethod.setCellValueFactory(new PropertyValueFactory<>("method"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        
        paymentTable.setOnMouseClicked(event -> selectPayment());
    }
    
    private void setupComboBoxes() {
        methodBox.getItems().addAll("Cash", "Card", "Online");
        statusBox.getItems().addAll("Paid", "Pending", "Failed");
        methodBox.setValue("Cash");
        statusBox.setValue("Paid");
    }
    
    private void setupSpinner() {
        SpinnerValueFactory<Double> valueFactory = new SpinnerValueFactory.DoubleSpinnerValueFactory(0, 100000, 0, 100);
        amountSpinner.setValueFactory(valueFactory);
    }
    
    private void loadMembers() {
        ObservableList<String> memberIDs = FXCollections.observableArrayList();
        memberDAO.getAllMembers().forEach(m -> memberIDs.add(m.getMemberID()));
        memberComboBox.setItems(memberIDs);
    }
    
    private void loadPayments() {
        paymentList = FXCollections.observableArrayList(paymentDAO.getAllPayments());
        paymentTable.setItems(paymentList);
        updateStats();
    }
    
    private void updateStats() {
        double revenue = paymentDAO.getTotalRevenue();
        totalRevenueLabel.setText(String.format("Rs %.2f", revenue));
        paidPaymentsLabel.setText(String.valueOf(paymentDAO.getPaidPayments()));
        pendingPaymentsLabel.setText(String.valueOf(paymentDAO.getPendingPayments()));
    }
    
    private void selectPayment() {
        Payment selected = paymentTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            memberComboBox.setValue(selected.getMemberID());
            amountSpinner.getValueFactory().setValue(selected.getAmount());
            paymentDatePicker.setValue(selected.getPaymentDate());
            methodBox.setValue(selected.getMethod());
            statusBox.setValue(selected.getStatus());
            receiptNoField.setText(selected.getReceiptNo());
        }
    }
    
    @FXML
    public void handleRecordPayment() {
        if (validateFields()) {
            String paymentID = "PAY" + (System.currentTimeMillis() % 10000);
            String receiptNo = "RCP-" + String.format("%04d", ++paymentCounter);
            
            Payment payment = new Payment(
                paymentID,
                memberComboBox.getValue(),
                amountSpinner.getValue(),
                paymentDatePicker.getValue(),
                methodBox.getValue(),
                statusBox.getValue(),
                receiptNo
            );
            
            if (paymentDAO.addPayment(payment)) {
                showAlert("Success", "Payment recorded successfully!\nReceipt: " + receiptNo);
                clearFields();
                loadPayments();
            } else {
                showAlert("Error", "Failed to record payment");
            }
        }
    }
    
    @FXML
    public void handleExportPDF() {
        showAlert("Info", "PDF export feature will be available soon");
    }
    
    @FXML
    public void handleClear() {
        clearFields();
    }
    
    private void clearFields() {
        memberComboBox.setValue(null);
        amountSpinner.getValueFactory().setValue(0.0);
        paymentDatePicker.setValue(LocalDate.now());
        methodBox.setValue("Cash");
        statusBox.setValue("Paid");
        receiptNoField.clear();
        paymentTable.getSelectionModel().clearSelection();
    }
    
    private boolean validateFields() {
        if (memberComboBox.getValue() == null || amountSpinner.getValue() <= 0) {
            showAlert("Validation Error", "Please select member and enter valid amount");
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
