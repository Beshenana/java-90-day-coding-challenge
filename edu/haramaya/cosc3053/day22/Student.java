package edu.haramaya.cosc3053.day22;

import java.io.Serializable;

public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private double gpa;
    private transient String password;

    public Student(String name, double gpa, String password) {
        this.name = name;
        this.gpa = gpa;
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public double getGpa() {
        return gpa;
    }

    public String getPassword() {
        return password;
    }
}