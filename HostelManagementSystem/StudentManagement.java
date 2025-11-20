import java.util.*;

public class StudentManagement {
    private List<Student> students = new ArrayList<>();
    public void addStudent(Student student){
        students.add(student);
        System.out.println("Added: "+ student);
    }
    public Student getStudent(String studentID){
        for (Student student:students){
            if (student.getStudentID().equals(studentID)){
                return student;
            }
        }
        return null;
    }
    public void deleteStudent(String studentID){
        for (int i=0;i<students.size();i++){
            if (students.get(i).getStudentID().equals(studentID)){
                students.remove(students.get(i));
            }
        }
    }
//Modified
    public void viewStudents() {
        System.out.println("Students List:");
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }
}
