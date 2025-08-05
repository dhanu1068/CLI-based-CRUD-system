package com.example;

public class Student {

    private int studentId;
    private String studentName;
    private double marks;

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Student(int studentId,String studentName,double marks) {
        this.marks = marks;
        this.studentId = studentId;
        this.studentName = studentName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "marks=" + marks +
                ", studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                '}';
    }

    public void display(){
        System.out.printf("ID: %d | Name: %s | Marks: %.2f%n", studentId, studentName, marks);
    }
}
