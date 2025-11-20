import java.util.ArrayList;

public class RoomManagement {
    private ArrayList<Room> rooms = new ArrayList<>();

    // Method to add a new room
    public void addRoom(Room room) {
        rooms.add(room);
    }
    public String retrieveRoom(String studentId){
        for (Room room:rooms){
            if (room.getStudentId().equals(studentId)){
                return room.getRoomId();
            }
        }
        return "";
    }
    // Method to allocate a room to a student
    public void allocateRoom(String roomId, String studentId) {
        boolean found = false; // Flag to track if the room was found
        for (Room room : rooms) {
            System.out.println("Checking room ID: " + room.getRoomId()); // Debug output
            if (room.getRoomId().equals(roomId)) {
                found = true; // Room found
                if (room.getStatus().equals("Unoccupied")) {
                    room.setStatus("Occupied");
                    room.setStudentId(studentId);
                    System.out.println("Room " + roomId + " has been allocated to student " + studentId);
                    return; // Exit after successful allocation
                } else {
                    System.out.println("Room " + roomId + " is already occupied.");
                    return; // Exit if room is occupied
                }
            }
        }
        // If the room was not found after the loop
        if (!found) {
            System.out.println("Room " + roomId + " does not exist.");
        }
    }

    // Method to deallocate a room
    public void deallocateRoom(String roomId) {
        for (Room room : rooms) {
            if (room.getRoomId().equals(roomId)) {
                if (room.getStatus().equals("Occupied")) {
                    room.setStatus("Unoccupied");
                    room.setStudentId(null);
                    System.out.println("Room " + roomId + " has been deallocated.");
                } else {
                    System.out.println("Room " + roomId + " is already unoccupied.");
                }
                return; // Exit after processing the room
            }
        }
        System.out.println("Room " + roomId + " does not exist.");
    }

    // Method to generate a report using a visitor
    public void generateReport(HostelVisitor visitor) {
        for (Room room : rooms) {
            room.accept(visitor);
        }
    }
}
