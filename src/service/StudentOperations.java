package service;

import model.Student;

public interface StudentOperations {

    void addStudent(Student student);

    void viewStudents();

    Student searchStudent(int studentId);

    void deleteStudent(int studentId);

}