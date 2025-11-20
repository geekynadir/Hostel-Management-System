public class Staff {
    private String name;
    private String staffID;
    private String position;
    private String contactInfo;

    public Staff(String name, String staffID, String position, String contactInfo) {
        this.name = name;
        this.staffID = staffID;
        this.position = position;
        this.contactInfo = contactInfo;
    }
    public String getName() { return name; }
    public String getStaffID() { return staffID; }
    public String getPosition() { return position; }
    public String getContactInfo() { return contactInfo; }

    public void setName(String name) { this.name = name; }
    public void setPosition(String position) { this.position = position; }
    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }

    public void manageComplaints(ComplaintManagement complaintManager){

    }
    @Override
    public String toString() {
        return "Staff{name='" + name + "', staffID='" + staffID + "', position='" + position + "', contactInfo='" + contactInfo + "'}";
    }
}

