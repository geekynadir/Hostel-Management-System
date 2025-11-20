public class Complaint {
    private String complaintId;
    private String Status;
    private String description;

    public Complaint(String complaintId, String status, String description) {
        this.complaintId = complaintId;
        Status = status;
        this.description = description;
    }

    public void accept(HostelVisitor visitor){
        visitor.visitComplaint(this);
    }
    public String getComplaintId() {
        return complaintId;
    }

    public String getStatus() {
        return Status;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public String getDescription() {
        return description;
    }
}

