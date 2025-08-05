package com.example;

import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> studentList=new ArrayList<>();

    public void addStudent(Student student) {
        boolean exists = studentList.stream().anyMatch(s -> s.getStudentId() == student.getStudentId());
        if (exists) {
            System.out.println("Student with this ID already exists.");
        } else {
            studentList.add(student);
            System.out.println("Student added.");
        }
    }

    public void viewAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students to display.");
        } else {
            System.out.println("Student List:");
            studentList.forEach(Student::display);
        }
    }

    public void updateStudent(int id, String newName, double newMarks) {
        studentList.stream()
                .filter(s -> s.getStudentId() == id)
                .findFirst()
                .ifPresentOrElse(
                        s -> {
                            s.setStudentName(newName);
                            s.setMarks(newMarks);
                            System.out.println("Student updated.");
                        },
                        () -> System.out.println("Student not found.")
                );
    }

    public void deleteStudent(int id) {
        boolean removed = studentList.removeIf(s -> s.getStudentId() == id);
        if (removed) {
            System.out.println("Student deleted.");
        } else {
            System.out.println("Student not found.");
        }
    }
}
