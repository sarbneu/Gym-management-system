// File: GymApp.java
// Save inside folder: GymManagement/
// THIS IS THE MAIN FILE - right click this in BlueJ and click "void main()"

public class GymApp {

    public static void main(String[] args) {

        GymManager     gm = GymManager.getInstance();
        BookingService bs = new BookingService(gm);

        // ── Add Staff ──────────────────────────────────────────────
        Staff s1 = new Staff("STF00001","James","Harrison","Class Instructor","07700900001");
        Staff s2 = new Staff("STF00002","Priya","Sharma","Personal Trainer","07700900002");
        Staff s3 = new Staff("STF00003","Leon","Carter","Gym Staff","07700900003");
        gm.addStaff(s1);
        gm.addStaff(s2);
        gm.addStaff(s3);

        // ── Add Rooms ──────────────────────────────────────────────
        Room r1 = new Room("RM0001","Main Hall",80);
        Room r2 = new Room("RM0002","Yoga Hall",25);
        Room r3 = new Room("RM0003","Small Dance Room",10);
        gm.addRoom(r1);
        gm.addRoom(r2);
        gm.addRoom(r3);

        // ── Add Classes ────────────────────────────────────────────
        GymClass c1 = new GymClass("CLS00001","Yoga Basics","Monday","09:00",20,s1);
        GymClass c2 = new GymClass("CLS00002","Zumba","Wednesday","18:00",25,s1);
        GymClass c3 = new GymClass("CLS00003","Pilates","Friday","10:00",15,s2);
        GymClass c4 = new GymClass("CLS00004","Tai Chi","Tuesday","07:30",12,s2);
        gm.addClass(c1);
        gm.addClass(c2);
        gm.addClass(c3);
        gm.addClass(c4);

        // ── Add Members ────────────────────────────────────────────
        Member m1 = new Member(
            "MBR00001","Alice","Johnson","07700800001",
            "12 Oak Street, Birmingham B1 1AA",
            "alice.j@email.com","1990-04-15",
            "Mild asthma","2024-01-10");

        Member m2 = new Member(
            "MBR00002","Brian","Smith","07700800002",
            "34 Pine Avenue, Birmingham B2 2BB",
            "brian.s@email.com","1985-08-22",
            null,"2024-02-01");

        Member m3 = new Member(
            "MBR00003","Chloe","Williams","07700800003",
            "56 Elm Road, Birmingham B3 3CC",
            "chloe.w@email.com","1998-11-30",
            "Knee injury - avoid high impact","2024-03-15");

        gm.addMember(m1);
        gm.addMember(m2);
        gm.addMember(m3);

        // ── Make Class Bookings ────────────────────────────────────
        System.out.println("\n── Class Bookings ───────────────────────────────────");
        bs.bookClass(m1, c1, "2026-03-10");
        bs.bookClass(m1, c2, "2026-03-10");
        bs.bookClass(m2, c3, "2026-03-10");
        bs.bookClass(m3, c1, "2026-03-10");

        // ── Make Facility Bookings ─────────────────────────────────
        System.out.println("\n── Facility Bookings ────────────────────────────────");
        bs.bookFacility(m1, r1, "2026-03-11", "10:00", "12:00");
        bs.bookFacility(m2, r2, "2026-03-12", "14:00", "16:00");
        bs.bookFacility(m3, r3, "2026-03-13", "09:00", "11:00");

        // ── Weekly Charges ─────────────────────────────────────────
        System.out.println("\n── Weekly Charges (week from 2026-03-09) ────────────");
        String weekStart = "2026-03-09";
        for (Member m : gm.getAllMembers()) {
            double charge = bs.calculateWeeklyCharge(m, weekStart);
            int    count  = bs.getWeeklyClassCount(m, weekStart);
            System.out.printf("  %-20s  classes: %d   charge: £%.2f%n",
                              m.getFullName(), count, charge);
        }

        // ── All Members ────────────────────────────────────────────
        System.out.println("\n── All Members ──────────────────────────────────────");
        for (Member m : gm.getAllMembers()) {
            System.out.println("  " + m.getDetails());
        }

        // ── All Staff ──────────────────────────────────────────────
        System.out.println("\n── All Staff ────────────────────────────────────────");
        for (Staff s : gm.getAllStaff()) {
            System.out.println("  " + s.getDetails());
        }

        // ── All Classes ────────────────────────────────────────────
        System.out.println("\n── All Classes ──────────────────────────────────────");
        for (GymClass gc : gm.getAllClasses()) {
            System.out.println("  " + gc.toString());
        }
    }
}
