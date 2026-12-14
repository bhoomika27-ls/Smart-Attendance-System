
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    String usn;
    String branch;
    int present = 0;
    int total = 0;

    Student(String name, String usn, String branch) {
        this.name = name;
        this.usn = usn;
        this.branch = branch;
    }

    void markAttendance(String status) {
        total++;

        if (status.equalsIgnoreCase("P")) {
            present++;
        }
    }

    double getPercentage() {
        if (total == 0) {
            return 0;
        }
        return (present * 100.0) / total;
    }
}

public class SmartAttendance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== SMART ATTENDANCE SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View All Students");
            System.out.println("4. View Attendance Report");
            System.out.println("5. Search Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();

                    boolean exists = false;

                    for (Student s : students) {
                        if (s.usn.equalsIgnoreCase(usn)) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Student already exists!");
                    } else {
                        students.add(new Student(name, usn, branch));
                        System.out.println("Student added successfully!");
                    }
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students available!");
                        break;
                    }

                    System.out.print("Enter USN: ");
                    String attendanceUsn = sc.nextLine();

                    Student found = null;

                    for (Student s : students) {
                        if (s.usn.equalsIgnoreCase(attendanceUsn)) {
                            found = s;
                            break;
                        }
                    }

                    if (found != null) {
                        System.out.print("Enter P for Present or A for Absent: ");
                        String status = sc.nextLine();

                        if (status.equalsIgnoreCase("P") ||
                            status.equalsIgnoreCase("A")) {
                            found.markAttendance(status);
                            System.out.println("Attendance marked successfully!");
                        } else {
                            System.out.println("Invalid attendance status!");
                        }
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;

                case 3:
                    System.out.println("\n===== STUDENT DETAILS =====");

                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        for (Student s : students) {
                            System.out.println("Name: " + s.name);
                            System.out.println("USN: " + s.usn);
                            System.out.println("Branch: " + s.branch);
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n===== ATTENDANCE REPORT =====");

                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        for (Student s : students) {
                            System.out.println("Name: " + s.name);
                            System.out.println("USN: " + s.usn);
                            System.out.println("Present: " + s.present);
                            System.out.println("Total Classes: " + s.total);
                            System.out.printf("Attendance: %.2f%%\n",
                                    s.getPercentage());
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter USN to search: ");
                    String searchUsn = sc.nextLine();

                    boolean foundStudent = false;

                    for (Student s : students) {
                        if (s.usn.equalsIgnoreCase(searchUsn)) {
                            System.out.println("Student Found!");
                            System.out.println("Name: " + s.name);
                            System.out.println("USN: " + s.usn);
                            System.out.println("Branch: " + s.branch);
                            System.out.printf("Attendance: %.2f%%\n",
                                    s.getPercentage());
                            foundStudent = true;
                            break;
                        }
                    }

                    if (!foundStudent) {
                        System.out.println("Student not found!");
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using Smart Attendance System!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
