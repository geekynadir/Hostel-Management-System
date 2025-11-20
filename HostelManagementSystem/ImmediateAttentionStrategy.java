public class ImmediateAttentionStrategy implements ComplaintHandlingStrategy{
    @Override
    public void handleComplaint(Complaint complaint){
        System.out.println("Handling complaint immediately: "+complaint.getDescription());
        complaint.setStatus("In Progress");
        System.out.println(complaint);
    }
}
