package edu.haramaya.cosc3053.Day42;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements StudentDAO {

    private final Connection connection;

    public StudentDAOImpl(Connection connection) {
        this.connection = connection;
    }

    // INSERT
    @Override
    public boolean addStudent(Student student) throws SQLException {

        String sql = "INSERT INTO Students "
                + "(student_id, full_name, email) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getFullName());
            ps.setString(3, student.getEmail());

            return ps.executeUpdate() > 0;
        }
    }

    // SELECT ONE STUDENT
    @Override
    public Student findStudentById(int studentId) throws SQLException {

        String sql = "SELECT * FROM Students WHERE student_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            try (ResultSet result = ps.executeQuery()) {

                if (result.next()) {
                    return new Student(
                            result.getInt("student_id"),
                            result.getString("full_name"),
                            result.getString("email")
                    );
                }
            }
        }

        return null;
    }

    // SELECT ALL STUDENTS
    @Override
    public List<Student> findAllStudents() throws SQLException {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM Students";

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet result = ps.executeQuery()) {

            while (result.next()) {

                Student student = new Student(
                        result.getInt("student_id"),
                        result.getString("full_name"),
                        result.getString("email")
                );

                students.add(student);
            }
        }

        return students;
    }

    // UPDATE
    @Override
    public boolean updateStudent(Student student) throws SQLException {

        String sql = "UPDATE Students SET full_name = ?, email = ? "
                + "WHERE student_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, student.getFullName());
            ps.setString(2, student.getEmail());
            ps.setInt(3, student.getStudentId());

            return ps.executeUpdate() > 0;
        }
    }

    // DELETE
    @Override
    public boolean deleteStudent(int studentId) throws SQLException {

        String sql = "DELETE FROM Students WHERE student_id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            return ps.executeUpdate() > 0;
        }
    }
}