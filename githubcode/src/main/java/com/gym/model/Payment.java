package com.gym.model;

import java.time.LocalDate;

public class Payment {
    
    private String paymentID;
    private String memberID;
    private double amount;
    private LocalDate paymentDate;
    private String method;
    private String status;
    private String receiptNo;
    
    public Payment(String paymentID, String memberID, double amount, 
                   LocalDate paymentDate, String method, String status, String receiptNo) {
        this.paymentID = paymentID;
        this.memberID = memberID;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.method = method;
        this.status = status;
        this.receiptNo = receiptNo;
    }
    
    // Getters and Setters
    public String getPaymentID() { return paymentID; }
    public String getMemberID() { return memberID; }
    public double getAmount() { return amount; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public String getMethod() { return method; }
    public String getStatus() { return status; }
    public String getReceiptNo() { return receiptNo; }
    
    public void setStatus(String status) { this.status = status; }
}
