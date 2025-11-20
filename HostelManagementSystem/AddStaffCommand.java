public class AddStaffCommand implements Command{
    private StaffManagement staffSystem;
    private Staff staff;
    public AddStaffCommand(StaffManagement staffSystem,Staff staff){
        this.staffSystem = staffSystem;
        this.staff = staff;
    }
    @Override
    public void execute(){
        staffSystem.addStaff(staff);
    }
    @Override
    public void undo(){
        staffSystem.removeStaff(staff.getStaffID());

    }
}
