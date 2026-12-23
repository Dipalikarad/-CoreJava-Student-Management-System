package service;

import java.util.HashMap;
import java.util.ArrayList;
import model.Student;

public class StudentManager implements StudentOperations {

    // Store student records
    private ArrayList<Student> students = new ArrayList<>();
    
    private HashMap<Integer, Student> studentMap = new HashMap<>();

    // Add Student
    @Override
    public void addStudent(Student student) {

        if (studentMap.containsKey(student.getStudentId())) {
            System.out.println("Error: Student ID already exists!");
            return;
        }

        students.add(student);
        studentMap.put(student.getStudentId(), student);

        System.out.println("Student added successfully!");
    }
    // View All Students
    @Override
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student student : students) {
            student.displayDetails();
            System.out.println("----------------------");
        }
    }

    // Search Student by ID
    @Override
    public Student searchStudent(int studentId) {

        return studentMap.get(studentId);
    }

    // Delete Student
    @Override
    public void deleteStudent(int studentId) {

        Student student = studentMap.get(studentId);

        if (student != null) {

            students.remove(student);
            studentMap.remove(studentId);

            System.out.println("Student deleted successfully!");

        } else {

            System.out.println("Student not found!");
        }
    }
}