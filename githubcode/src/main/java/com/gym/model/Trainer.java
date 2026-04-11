package com.gym.model;

/**
 * Trainer - Concrete Class
 * Demonstrates Inheritance from Person
 */
public class Trainer extends Person {
    
    private String trainerID;
    private String specialization;
    private int experience;
    private String availability;
    
    public Trainer(String id, String name, String email, String phone,
                   String specialization, int experience, String availability) {
        super(id, name, email, phone);
        this.trainerID = id;
        this.specialization = specialization;
        this.experience = experience;
        this.availability = availability;
    }
    
    @Override
    public String getInfo() {
        return "Trainer[" + trainerID + "] " + getName() + " | " + specialization + 
               " | Exp: " + experience + "yrs | " + availability;
    }
    
    // Getters and Setters
    public String getTrainerID() { return trainerID; }
    public String getSpecialization() { return specialization; }
    public int getExperience() { return experience; }
    public String getAvailability() { return availability; }
    
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setExperience(int experience) { this.experience = experience; }
    public void setAvailability(String availability) { this.availability = availability; }
}
