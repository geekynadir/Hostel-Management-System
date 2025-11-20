public class AddStudentCommand implements Command{
    private StudentManagement studentSystem;
    private Student student;
    public AddStudentCommand(StudentManagement studentSystem,Student student){
        this.studentSystem = studentSystem;
        this.student = student;
    }

    @Override
    public void execute(){
        studentSystem.addStudent(student);
    }
    @Override
    public void undo(){
        studentSystem.deleteStudent(student.getStudentID());
    }
}
