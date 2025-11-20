public class Room {
    private String roomId;
    private String status;
    private String studentId;

    public Room(String roomId, String status, String studentId) {
        this.roomId = roomId;
        this.status = status;
        this.studentId = studentId;
    }

    public void accept(HostelVisitor visitor){
        visitor.visitRoom(this);
    }
    public String getRoomId() {
        return roomId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }
}
