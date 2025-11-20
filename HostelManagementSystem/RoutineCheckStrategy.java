public class RoutineCheckStrategy implements ComplaintHandlingStrategy{
    @Override
    public void handleComplaint(Complaint complaint){
        System.out.println("Scheduling Complaint for routine check");
        complaint.setStatus("Scheduled");
    }
}
