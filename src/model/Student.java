package model;

public class Student extends Person {

    private int studentId;
    private String courseName;
    private double marks;

    // Constructor
    public Student(int studentId, String name,
                   String email, String mobileNumber,
                   String courseName, double marks,
                   String address) {

        super(name, email, mobileNumber, address);

        this.studentId = studentId;
        this.courseName = courseName;
        this.marks = marks;
    }

    // Method Overriding
    @Override
    public void displayRole() {
        System.out.println("I am a Student.");
    }

    // Getters and Setters
    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    // Display Student Details
    public void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Mobile: " + getMobileNumber());
        System.out.println("Course: " + courseName);
        System.out.println("Marks: " + marks);
        System.out.println("Address: " + getAddress());
    }

    // Method Overloading - Version 1
    public void displayDetails(String message) {

        System.out.println(message);
        displayDetails();
    }

    // Method Overloading - Version 2
    public void displayDetails(boolean showMarks) {

        System.out.println("Student Name: " + getName());

        if (showMarks) {
            System.out.println("Marks: " + marks);
        }
    }
}