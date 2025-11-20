import java.util.ArrayList;
import java.util.List;

public class ComplaintManagement {
    private List<Complaint> complaints = new ArrayList<>();
    private ComplaintHandlingStrategy handlingStrategy;

    public void setHandlingStrategy(ComplaintHandlingStrategy handlingStrategy) {
        this.handlingStrategy = handlingStrategy;
    }

    public void logComplaint(Complaint complaint) {
        complaints.add(complaint);
    }

    public Complaint getComplaintById(String complaintId) {
        for (Complaint complaint : complaints) {
            if (complaint.getComplaintId().equals(complaintId)) {
                return complaint; // Return the found complaint
            }
        }
        return null; // Return null if not found
    }

    public void handleComplaint(String complaintId) {
        Complaint complaint = getComplaintById(complaintId); // Use the new method
        if (complaint != null && handlingStrategy != null) {
            handlingStrategy.handleComplaint(complaint);
        } else {
            System.out.println("Complaint not found or no strategy set.");
        }
    }

    public void markComplaintAsResolved(String complaintId) {
        Complaint complaint = getComplaintById(complaintId); // Use the new method
        if (complaint != null) {
            complaint.setStatus("Resolved");
        } else {
            System.out.println("Complaint not found.");
        }
    }

    public void generateComplaintReport(HostelVisitor visitor) {
        for (Complaint complaint : complaints) {
            complaint.accept(visitor);
        }
    }

    //New Method
    public List<Complaint> getComplaints() {
        return complaints; // Return the list of complaints
    }
}
