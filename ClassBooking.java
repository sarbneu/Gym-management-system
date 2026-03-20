// File: ClassBooking.java
// Save inside folder: GymManagement/

public class ClassBooking extends Booking {

    private GymClass gymClass;

    public ClassBooking(String bookingID, String bookingDate,
                        Member member, GymClass gymClass) {
        super(bookingID, bookingDate, member);
        this.gymClass = gymClass;
    }

    public GymClass getGymClass() { return gymClass; }

    @Override
    public String getBookingType() { return "Class Booking"; }

    @Override
    public String getSummary() {
        return "ID: " + getBookingID()
             + " | " + getMember().getFullName()
             + " -> "  + gymClass.getClassName()
             + " (" + gymClass.getDay() + " " + gymClass.getClassTime() + ")";
    }
}
