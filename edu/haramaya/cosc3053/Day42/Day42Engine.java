package edu.haramaya.cosc3053.Day42;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.List;

public class Day42Engine {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/day40_jdbc_db";
        String username = "root";
        String password = "";

        System.out.println(
                "=== DAY 42: DATA ACCESS OBJECT (DAO) PATTERN ARCHITECTURE ==="
        );

        try (Connection connection =
                     DriverManager.getConnection(url, username, password)) {

            // Initialize DAO
            StudentDAO studentDAO = new StudentDAOImpl(connection);

            // Retrieve students through DAO
            List<Student> students = studentDAO.findAllStudents();

            // Validate the result
            if (students == null) {
                throw new IllegalStateException(
                        "Student list should not be null."
                );
            }

            System.out.println("Execution Completed Successfully.");

        } catch (SQLException e) {

            System.out.println("Database error: " + e.getMessage());
        }
    }
}