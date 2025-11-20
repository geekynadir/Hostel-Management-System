import java.util.*;
public class Student {
    private String name;
    private String studentID;
    private int age;
    private String contactInfo;
    private ComplaintManagement complaintManager;
    public Student(String name,String studentID,int age,String contactInfo){
        this.name = name;
        this.studentID = studentID;
        this.age = age;
        this.contactInfo = contactInfo;
    }
    public String getStudentID(){
        return this.studentID;
    }


    @Override
    public String toString(){
        return "Student{" + "name='" + name + '\'' + ", studentID='" + studentID + '\'' +", age=" + age + ", contactInfo='" + contactInfo + '\'' + '}';
    }
}
