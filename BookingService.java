// File: BookingService.java
// Save inside folder: GymManagement/

public class BookingService {

    private GymManager gymManager;

    private static final double WEEKLY_FEE        = 10.0;
    private static final double EXTRA_CLASS_FEE   = 5.0;
    private static final int    FREE_CLASS_LIMIT  = 5;

    public BookingService(GymManager gymManager) {
        this.gymManager = gymManager;
    }

    // Book a class for a member
    public ClassBooking bookClass(Member member, GymClass gymClass, String bookingDate) {
        String id = String.format("CBK%05d", gymManager.getAllClassBookings().size() + 1);
        ClassBooking cb = new ClassBooking(id, bookingDate, member, gymClass);
        gymManager.addClassBooking(cb);
        System.out.println("Class booked  -> " + cb.getSummary());
        return cb;
    }

    // Book a facility room for a member
    public FacilityBooking bookFacility(Member member, Room room,
                                         String bookingDate, String startTime, String endTime) {
        String id = String.format("BKG%05d", gymManager.getAllFacilityBookings().size() + 1);
        FacilityBooking fb = new FacilityBooking(id, bookingDate, member, room, startTime, endTime);
        gymManager.addFacilityBooking(fb);
        System.out.println("Facility booked -> " + fb.getSummary());
        return fb;
    }

    // Count how many classes a member booked from a given week start date
    public int getWeeklyClassCount(Member member, String weekStart) {
        int count = 0;
        for (ClassBooking cb : gymManager.getAllClassBookings()) {
            boolean sameMember = cb.getMember().getPersonID().equals(member.getPersonID());
            boolean inWeek     = cb.getBookingDate().compareTo(weekStart) >= 0;
            if (sameMember && inWeek) count++;
        }
        return count;
    }

    // Calculate weekly charge: £10 base + £5 for every class above 5
    public double calculateWeeklyCharge(Member member, String weekStart) {
        int total  = getWeeklyClassCount(member, weekStart);
        int extra  = Math.max(0, total - FREE_CLASS_LIMIT);
        return WEEKLY_FEE + (extra * EXTRA_CLASS_FEE);
    }
}
