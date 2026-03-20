// File: Staff.java
// Save inside folder: GymManagement/

public class Staff extends Person {

    private String staffRole;

    public Staff(String staffID, String firstName, String surname,
                 String staffRole, String phone) {
        super(staffID, firstName, surname, phone);
        this.staffRole = staffRole;
    }

    public String getRole()           { return staffRole; }
    public void   setRole(String role){ this.staffRole = role; }

    @Override
    public String getDetails() {
        return "[STAFF] " + getFullName()
             + " | ID: "   + getPersonID()
             + " | Role: " + staffRole;
    }
}
