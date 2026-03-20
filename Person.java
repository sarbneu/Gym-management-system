// File: Person.java
// Save inside folder: GymManagement/

public abstract class Person {

    private String personID;
    private String firstName;
    private String surname;
    private String phone;

    public Person(String personID, String firstName, String surname, String phone) {
        this.personID  = personID;
        this.firstName = firstName;
        this.surname   = surname;
        this.phone     = phone;
    }

    public String getPersonID()  { return personID;  }
    public String getFirstName() { return firstName; }
    public String getSurname()   { return surname;   }
    public String getPhone()     { return phone;     }
    public String getFullName()  { return firstName + " " + surname; }

    public void setPhone(String phone) { this.phone = phone; }

    public abstract String getDetails();
}
