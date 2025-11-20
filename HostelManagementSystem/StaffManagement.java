import java.util.ArrayList;
import java.util.List;

public class StaffManagement {
    private List<Staff> staffList = new ArrayList<>();

    public Staff getStaffByID(String staffID){
        for (Staff staff:staffList){
            if (staff.getStaffID().equals(staffID)){
                return staff;
            }
        }
        return null;
    }
    public void addStaff(Staff staff){
        staffList.add(staff);
        System.out.println("Added: "+staff);
    }
    public void removeStaff(String staffID){
        staffList.removeIf(staff -> staff.getStaffID().equals(staffID));
        System.out.println("Removed Staff with ID: "+staffID);
    }

    //Updated
    public void viewStaff() {
        System.out.println("Staff List:");
        if (staffList.isEmpty()) {
            System.out.println("No staff available.");
        } else {
            for (Staff staff : staffList) {
                System.out.println(staff);
            }
        }
    }
}
