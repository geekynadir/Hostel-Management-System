import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManagement studentManager = new StudentManagement(); // Manage student operations
        ComplaintManagement complaintManager = new ComplaintManagement(); // Manage complaints
        CommandInvoker invoker = new CommandInvoker();
        RoomManagement roomManager = new RoomManagement();
        StaffManagement staffManager = new StaffManagement();
        Provost provost = Provost.getInstance("ABC", "E001", "abc@gmail.com");
        Warden warden = Warden.getInstance("BCD", "E002", "bcd@gmail.com");
        ReportVisitor reportVisitor = new ReportVisitor();

        Scanner scanner = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("Choose an operation:");
            System.out.println("1. Student Operations");
            System.out.println("2. Warden Operations");
            System.out.println("3. Provost Operations");
            System.out.println("4. Exit");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline

            if (choice == 1) { // Student Operations
                while (true) {
                    System.out.println("Choose an operation:");
                    System.out.println("1. Log Complaint");
                    System.out.println("2. View Profile");
                    System.out.println("3. Back to Main Menu");
                    int studentChoice = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline

                    if (studentChoice == 1) {
                        // Log Complaint
                        String complaintId = "C" + (complaintManager.getComplaints().size() + 1);
                        System.out.println("Enter complaint details:");
                        String details = scanner.nextLine(); // Use nextLine() to capture full detail
                        Complaint complaint = new Complaint(complaintId, "Pending", details);
                        complaintManager.logComplaint(complaint); // Use the complaint manager to log
                        System.out.println("Complaint logged: " + details);
                    } else if (studentChoice == 2) {
                        // View Profile
                        System.out.println("Enter student Id:");
                        String studentID = scanner.nextLine();
                        Student student = studentManager.getStudent(studentID);
                        System.out.println(student);
                    } else if (studentChoice == 3) {
                        break; // Back to Main Menu
                    }
                }
            } else if (choice == 2) { // Warden Operations
                while (true) {
                    System.out.println("Choose an operation:");
                    System.out.println("1. Add Student");
                    System.out.println("2. Delete Student");
                    System.out.println("3. Manage Rooms");
                    System.out.println("4. View Students");
                    System.out.println("5. Back to Main Menu");
                    int wardenChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (wardenChoice == 1) {
                        // Add Student
                        System.out.println("Enter student details (name, ID, age, contact):");
                        String name = scanner.nextLine();
                        String studentID = scanner.nextLine();
                        int age = scanner.nextInt();
                        scanner.nextLine();
                        String contact = scanner.nextLine();
                        warden.addStudent(name, studentID, age, contact, studentManager,invoker);
                    } else if (wardenChoice==2) {
                        System.out.println("Enter student Id");
                        String studentID = scanner.nextLine();
                        warden.deleteStudent(studentID,studentManager, invoker,roomManager);
                        System.out.println("Student Removed Successfully ");
                    } else if (wardenChoice == 3) {
                        while (true) {
                            System.out.println("Choose room operation:");
                            System.out.println("1. Allocate Room");
                            System.out.println("2. Deallocate Room");
                            System.out.println("3. Add Room");
                            System.out.println("4. Generate Room Report.");
                            System.out.println("5. Back to Warden Operations");
                            int roomChoice = scanner.nextInt();
                            scanner.nextLine();

                            if (roomChoice == 1) {
                                // Allocate Room
                                System.out.println("Enter room ID to allocate:");
                                String roomId = scanner.nextLine();
                                System.out.println("Enter student ID to allocate the room to:");
                                String studentId = scanner.nextLine();
                                roomManager.allocateRoom(roomId, studentId);
                                System.out.println("Room " + roomId + " allocated to student " + studentId);
                            } else if (roomChoice == 2) {
                                // Deallocate Room
                                System.out.println("Enter room ID to deallocate:");
                                String roomId = scanner.nextLine();
                                roomManager.deallocateRoom(roomId);
                                System.out.println("Room " + roomId + " deallocated.");
                            } else if (roomChoice==3) {
                                System.out.println("Enter roomId");
                                String roomId = scanner.nextLine();
                                roomManager.addRoom(new Room(roomId,"Unoccupied",null));

                            } else if (roomChoice==4) {
                                roomManager.generateReport(reportVisitor);

                            } else if (roomChoice == 5) {
                                break; // Back to Warden Operations
                            }
                        }
                    } else if (wardenChoice == 4) {
                        // View Students
                        studentManager.viewStudents();
                    } else if (wardenChoice == 5) {
                        break; // Back to Main Menu
                    }
                }
            } else if (choice == 3) { // Provost Operations
                while (true) {
                    System.out.println("Choose an operation:");
                    System.out.println("1. Add Staff");
                    System.out.println("2. Delete Staff");
                    System.out.println("3. View Staff");
                    System.out.println("4. Handle Complaint");
                    System.out.println("5. Mark Complaint as Resolved");
                    System.out.println("6. Back to Main Menu");
                    int provostChoice = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline

                    if (provostChoice == 1) {
                        System.out.println("Enter staff details (name, ID, position, contact):");
                        String name = scanner.nextLine();
                        String staffID = scanner.nextLine();
                        String position = scanner.nextLine();
                        String contact = scanner.nextLine();
                        provost.addStaff(name, staffID, position, contact, staffManager);
                    } else if (provostChoice == 2) {
                        System.out.println("Enter staff ID to delete:");
                        String staffID = scanner.nextLine();
                        provost.deleteStaff(staffID, staffManager);
                    } else if (provostChoice == 3) {
                        staffManager.viewStaff();
                    } else if (provostChoice == 4) {
                        System.out.println("Enter complaint ID to handle:");
                        String complaintID = scanner.nextLine();
                         // Assuming this method exists
                        provost.handleComplaint(complaintID,complaintManager);
                    } else if (provostChoice == 5) {
                        System.out.println("Enter complaint ID to mark as resolved:");
                        String complaintID = scanner.nextLine();
                        provost.markComplaintResolved(complaintID, complaintManager);
                    } else if (provostChoice == 6) {
                        break; // Go back to main menu
                    }
                }
            } else if (choice == 4) {
                break; // Exit the loop
            }
        }
        scanner.close();
    }
}






  /*
                StudentManagement studentSystem = new StudentManagement();
                CommandInvoker invoker = new CommandInvoker();

                // Add a student
                Student student1 = new Student("John Doe", "S001", 20, "john@example.com");
                Command addStudentCommand = new StudentCommand(studentSystem, student1, StudentCommand.Operation.ADD);
                invoker.executeCommand(addStudentCommand);
                studentSystem.viewStudents();

                // Edit student details
                Student student2 = new Student("Johnathan Doe", "S001", 21, "johnathan@example.com");
                addStudentCommand = new StudentCommand(studentSystem, student1, StudentCommand.Operation.ADD);
                invoker.executeCommand(addStudentCommand);
                studentSystem.viewStudents();

                // Undo edit
                invoker.undoCommand();
                studentSystem.viewStudents();

                // Delete student
                Command deleteStudentCommand = new StudentCommand(studentSystem, "S001", StudentCommand.Operation.DELETE);
                invoker.executeCommand(deleteStudentCommand);
                studentSystem.viewStudents();


                //Staff Commands Demo
                StaffManagement staffSystem = new StaffManagement();
                //Add Staff
                Staff staff1 = new Staff("Alice Smith", "ST001", "Warden", "alice@example.com");
                Command addStaffCommand = new StaffCommand(staffSystem, staff1, StaffCommand.Operation.ADD);
                invoker.executeCommand(addStaffCommand);
                staffSystem.viewStaff();

                //DELETE STAFF
                Command removeStaffCommand = new StaffCommand(staffSystem, "ST001", StaffCommand.Operation.DELETE);
                invoker.executeCommand(removeStaffCommand);
                staffSystem.viewStaff();

                 */

                /*
                RoomManagement roomManager = new RoomManagement();
                ComplaintManagement complaintManager = new ComplaintManagement();
                HostelVisitor reportVisitor = new ReportVisitor();
                roomManager.addRoom(new Room("R101", "Occupied","S001"));
                roomManager.addRoom(new Room("R102", "Unoccupied",null));
                complaintManager.logComplaint(new Complaint("C001", "Pending", "Leaking faucet in Room 101."));
                complaintManager.logComplaint(new Complaint("C002", "Resolved", "Heating issue in Room 102 fixed."));
                roomManager.generateReport(reportVisitor);
                complaintManager.generateComplaintReport(reportVisitor);
                */

