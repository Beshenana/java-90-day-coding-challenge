package edu.haramaya.cosc3053.Day42;

public class Student {

    private int studentId;
    private String fullName;
    private String email;

    public Student(int studentId, String fullName, String email) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Student ID: " + studentId
                + ", Name: " + fullName
                + ", Email: " + email;
    }
}