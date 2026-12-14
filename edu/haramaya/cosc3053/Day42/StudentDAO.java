package edu.haramaya.cosc3053.Day42;

import java.sql.SQLException;
import java.util.List;

public interface StudentDAO {

    boolean addStudent(Student student) throws SQLException;

    Student findStudentById(int studentId) throws SQLException;

    List<Student> findAllStudents() throws SQLException;

    boolean updateStudent(Student student) throws SQLException;

    boolean deleteStudent(int studentId) throws SQLException;
}