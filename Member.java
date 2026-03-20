// File: Member.java
// Save inside folder: GymManagement/

public class Member extends Person {

    private String address;
    private String email;
    private String dateOfBirth;
    private String medicalConditions;
    private String membershipStartDate;

    public Member(String memberID, String firstName, String surname, String phone,
                  String address, String email, String dateOfBirth,
                  String medicalConditions, String membershipStartDate) {
        super(memberID, firstName, surname, phone);
        this.address             = address;
        this.email               = email;
        this.dateOfBirth         = dateOfBirth;
        this.medicalConditions   = medicalConditions;
        this.membershipStartDate = membershipStartDate;
    }

    public String getAddress()             { return address;             }
    public String getEmail()               { return email;               }
    public String getDateOfBirth()         { return dateOfBirth;         }
    public String getMedicalConditions()   { return medicalConditions;   }
    public String getMembershipStartDate() { return membershipStartDate; }

    @Override
    public String getDetails() {
        return "[MEMBER] " + getFullName()
             + " | ID: "    + getPersonID()
             + " | Email: " + email
             + " | Since: " + membershipStartDate;
    }
}
