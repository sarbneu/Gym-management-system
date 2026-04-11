package com.gym.model;

/**
 * Person - Abstract Base Class
 * Demonstrates Encapsulation (private fields) and Abstraction (abstract methods)
 */
public abstract class Person {
    
    // Encapsulation: private fields with public accessors
    private String personID;
    private String name;
    private String email;
    private String phone;
    
    // Constructor
    public Person(String id, String name, String email, String phone) {
        this.personID = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
    
    // Abstraction: abstract method that subclasses must implement
    public abstract String getInfo();
    
    // Encapsulation: public getters
    public String getPersonID() { return personID; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    
    // Encapsulation: public setters
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
}
