// File: FacilityBooking.java
// Save inside folder: GymManagement/

public class FacilityBooking extends Booking {

    private Room   room;
    private String startTime;
    private String endTime;

    public FacilityBooking(String bookingID, String bookingDate,
                           Member member, Room room,
                           String startTime, String endTime) {
        super(bookingID, bookingDate, member);
        this.room      = room;
        this.startTime = startTime;
        this.endTime   = endTime;
    }

    public Room   getRoom()      { return room;      }
    public String getStartTime() { return startTime; }
    public String getEndTime()   { return endTime;   }

    @Override
    public String getBookingType() { return "Facility Hire"; }

    @Override
    public String getSummary() {
        return "ID: " + getBookingID()
             + " | " + getMember().getFullName()
             + " booked " + room.getRoomName()
             + " | " + startTime + " - " + endTime
             + " on " + getBookingDate();
    }
}
