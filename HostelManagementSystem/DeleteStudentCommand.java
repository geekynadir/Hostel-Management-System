public class DeleteStudentCommand implements Command{
    private StudentManagement studentSystem;
    private String studentID;
    private Student previousState;

    public DeleteStudentCommand(StudentManagement studentSystem,String studentID){
        this.studentSystem = studentSystem;
        this.studentID = studentID;
    }

    @Override
    public void execute(){
        previousState = studentSystem.getStudent(studentID);
        studentSystem.deleteStudent(studentID);
    }
    @Override
    public void undo(){
        if (previousState!=null){
            studentSystem.addStudent(previousState);
        }
    }
}
