package app;

import model.Student;
import service.StudentManager;

public class Main {

    public static void main(String[] args) {

        // Create StudentManager object
        StudentManager manager = new StudentManager();

        // Create Student objects
        Student s1 = new Student(
                101, "Dipali", "dipali@gmail.com",
                "9876543210", "Computer Science", 85.5, "Parbhani"
        );

        Student s2 = new Student(
                102, "Priya", "priya@gmail.com",
                "9876543211", "Information Technology", 90, "Parbhani"
        );

        // 1. Add Students
        System.out.println("===== ADD STUDENTS =====");
        manager.addStudent(s1);
        manager.addStudent(s2);

        // 2. View All Students
        System.out.println("\n===== ALL STUDENTS =====");
        manager.viewStudents();

        // 3. Search Student
        System.out.println("\n===== SEARCH STUDENT =====");

        Student result = manager.searchStudent(101);

        if (result != null) {
            System.out.println("Student Found!");
            result.displayDetails();
        } else {
            System.out.println("Student Not Found!");
        }

        // 4. Delete Student
        System.out.println("\n===== DELETE STUDENT =====");
        manager.deleteStudent(102);

        // 5. View Students After Delete
        System.out.println("\n===== STUDENTS AFTER DELETE =====");
        manager.viewStudents();
    }
}