// File: Room.java
// Save inside folder: GymManagement/

public class Room {

    private String roomID;
    private String roomName;
    private int    maxCapacity;

    public Room(String roomID, String roomName, int maxCapacity) {
        this.roomID      = roomID;
        this.roomName    = roomName;
        this.maxCapacity = maxCapacity;
    }

    public String getRoomID()      { return roomID;      }
    public String getRoomName()    { return roomName;    }
    public int    getMaxCapacity() { return maxCapacity; }

    @Override
    public String toString() {
        return roomID + " | " + roomName + " | Capacity: " + maxCapacity;
    }
}
