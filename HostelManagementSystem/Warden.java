public class Warden extends Staff {
    private static Warden instance;

    private Warden(String name, String staffID, String position, String contactInfo) {
        super(name, staffID, position, contactInfo);
    }

    public static Warden getInstance(String name, String staffID, String contactInfo) {
        // Check if instance is null before creating a new one
        if (instance == null) {
            instance = new Warden(name, staffID, "Warden", contactInfo);
        }
        return instance;
    }

    public void addStudent(String name, String studentID, int age, String contactInfo, StudentManagement studentManager,CommandInvoker invoker ) {
        Student student = new Student(name, studentID, age, contactInfo);
        Command addStudentCommand = new AddStudentCommand(studentManager,student);
        invoker.executeCommand(addStudentCommand);
    }

    public void deleteStudent(String studentID, StudentManagement studentManager,CommandInvoker invoker,RoomManagement roomManager) {
        Command deleteStudentCommand = new DeleteStudentCommand(studentManager,studentID);
        roomManager.deallocateRoom(roomManager.retrieveRoom(studentID));
        invoker.executeCommand(deleteStudentCommand);
    }

}
