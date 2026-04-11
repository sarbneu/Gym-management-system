package com.gym.model;

import java.time.LocalDate;

public class Equipment {
    
    private String equipmentID;
    private String equipmentName;
    private String category;
    private String status;
    private LocalDate lastMaintDate;
    private double cost;
    private LocalDate purchaseDate;
    
    public Equipment(String equipmentID, String equipmentName, String category,
                     String status, LocalDate lastMaintDate, double cost, LocalDate purchaseDate) {
        this.equipmentID = equipmentID;
        this.equipmentName = equipmentName;
        this.category = category;
        this.status = status;
        this.lastMaintDate = lastMaintDate;
        this.cost = cost;
        this.purchaseDate = purchaseDate;
    }
    
    // Getters and Setters
    public String getEquipmentID() { return equipmentID; }
    public String getEquipmentName() { return equipmentName; }
    public String getCategory() { return category; }
    public String getStatus() { return status; }
    public LocalDate getLastMaintDate() { return lastMaintDate; }
    public double getCost() { return cost; }
    public LocalDate getPurchaseDate() { return purchaseDate; }
    
    public void setStatus(String status) { this.status = status; }
    public void setLastMaintDate(LocalDate lastMaintDate) { this.lastMaintDate = lastMaintDate; }
}
