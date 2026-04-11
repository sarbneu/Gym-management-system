package com.gym.model;

import java.time.LocalDate;

/**
 * Member - Concrete Class
 * Demonstrates Inheritance (extends Person) and Polymorphism (@Override getInfo())
 */
public class Member extends Person {
    
    private String memberID;
    private LocalDate joinDate;
    private String status;
    private String membershipType;
    private String address;
    
    public Member(String id, String name, String email, String phone, 
                  LocalDate joinDate, String status, String membershipType, String address) {
        super(id, name, email, phone);
        this.memberID = id;
        this.joinDate = joinDate;
        this.status = status;
        this.membershipType = membershipType;
        this.address = address;
    }
    
    // Polymorphism: overridden method
    @Override
    public String getInfo() {
        return "Member[" + memberID + "] " + getName() + " | " + membershipType + 
               " | Status: " + status + " | Phone: " + getPhone();
    }
    
    // Getters and Setters
    public String getMemberID() { return memberID; }
    public LocalDate getJoinDate() { return joinDate; }
    public String getStatus() { return status; }
    public String getMembershipType() { return membershipType; }
    public String getAddress() { return address; }
    
    public void setStatus(String status) { this.status = status; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }
    public void setAddress(String address) { this.address = address; }
}
