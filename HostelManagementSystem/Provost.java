public class Provost extends Staff{
    private static Provost instance;
    public Provost(String name, String staffID, String position, String contactInfo) {
        super(name, staffID, position, contactInfo);
    }
    public static Provost getInstance(String name,String staffID,String contactInfo){
        if (instance == null){
            instance = new Provost(name,staffID,"Provost",contactInfo);
        }
        return instance;
    }

    //add staff method
    public void addStaff(String name, String staffID, String position, String contactInfo, StaffManagement staffManager) {
        Staff staff = new Staff(name, staffID, position, contactInfo);
        Command addStaffCommand = new AddStaffCommand(staffManager,staff);
        CommandInvoker invoker = new CommandInvoker();
        invoker.executeCommand(addStaffCommand);
    }


    //delete staff method
    public void deleteStaff(String staffID, StaffManagement staffManager) {
        Command deleteStaffCommand = new DeleteStaffCommand(staffManager,staffID);
        CommandInvoker invoker = new CommandInvoker();
        invoker.executeCommand(deleteStaffCommand);
    }
//modified
public void handleComplaint(String complaintId,ComplaintManagement complaintManager) {
    // Logic to handle the complaint (e.g., review, assign, etc.)
    System.out.println("Handling complaint: " + complaintId);
    ImmediateAttentionStrategy strategy = new ImmediateAttentionStrategy();
    complaintManager.setHandlingStrategy(strategy);
    complaintManager.handleComplaint(complaintId);
}

    // Mark complaint as resolved
    public void markComplaintResolved(String complaintID, ComplaintManagement complaintManager) {
        complaintManager.markComplaintAsResolved(complaintID);
        System.out.println("Marked complaint with ID: " + complaintID + " as resolved.");
    }

}
