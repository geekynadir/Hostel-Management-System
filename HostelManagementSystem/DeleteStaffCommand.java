public class DeleteStaffCommand implements Command{
    private StaffManagement staffSystem;
    private String staffID;
    private Staff previousState;

    public DeleteStaffCommand(StaffManagement staffSystem, String staffID) {
        this.staffSystem = staffSystem;
        this.staffID = staffID;
    }

    @Override
    public void execute(){
        previousState = staffSystem.getStaffByID(staffID);
        staffSystem.removeStaff(staffID);
    }
    @Override
    public void undo(){
        if (previousState!=null){
            staffSystem.addStaff(previousState);
        }
    }
}
