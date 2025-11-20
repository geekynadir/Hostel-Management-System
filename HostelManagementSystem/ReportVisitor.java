public class ReportVisitor implements HostelVisitor{
    @Override
    public void visitRoom(Room room){
        System.out.println("Room ID:"+room.getRoomId()+", Status: "+room.getStatus()+", Occupied By: "+room.getStudentId());
    }
    @Override
    public void visitComplaint(Complaint complaint){
        System.out.println("Complaint ID: "+ complaint.getComplaintId()+", Status: "+ complaint.getStatus()+", Description: "+complaint.getDescription());
    }
}
