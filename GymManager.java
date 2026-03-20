// File: GymManager.java
// Save inside folder: GymManagement/

import java.util.ArrayList;
import java.util.List;

public class GymManager {

    // Singleton - one instance only
    private static GymManager instance;

    private List<Member>          members          = new ArrayList<>();
    private List<Staff>           staffList        = new ArrayList<>();
    private List<Room>            rooms            = new ArrayList<>();
    private List<GymClass>        classes          = new ArrayList<>();
    private List<FacilityBooking> facilityBookings = new ArrayList<>();
    private List<ClassBooking>    classBookings    = new ArrayList<>();

    // Private constructor - stops anyone doing new GymManager()
    private GymManager() {}

    public static GymManager getInstance() {
        if (instance == null) {
            instance = new GymManager();
        }
        return instance;
    }

    // Add methods
    public void addMember(Member m)                   { members.add(m);          }
    public void addStaff(Staff s)                     { staffList.add(s);        }
    public void addRoom(Room r)                       { rooms.add(r);            }
    public void addClass(GymClass g)                  { classes.add(g);          }
    public void addFacilityBooking(FacilityBooking fb){ facilityBookings.add(fb);}
    public void addClassBooking(ClassBooking cb)      { classBookings.add(cb);   }

    // Find a member by their ID
    public Member findMemberByID(String id) {
        for (Member m : members) {
            if (m.getPersonID().equals(id)) return m;
        }
        return null;
    }

    // Get all lists
    public List<Member>          getAllMembers()           { return members;          }
    public List<Staff>           getAllStaff()             { return staffList;        }
    public List<Room>            getAllRooms()             { return rooms;            }
    public List<GymClass>        getAllClasses()           { return classes;          }
    public List<ClassBooking>    getAllClassBookings()     { return classBookings;    }
    public List<FacilityBooking> getAllFacilityBookings()  { return facilityBookings; }
}
