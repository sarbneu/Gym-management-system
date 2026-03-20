// File: Booking.java
// Save inside folder: GymManagement/

public abstract class Booking {

    private String bookingID;
    private String bookingDate;
    private Member member;

    public Booking(String bookingID, String bookingDate, Member member) {
        this.bookingID   = bookingID;
        this.bookingDate = bookingDate;
        this.member      = member;
    }

    public String getBookingID()   { return bookingID;   }
    public String getBookingDate() { return bookingDate; }
    public Member getMember()      { return member;      }

    public abstract String getBookingType();
    public abstract String getSummary();
}
