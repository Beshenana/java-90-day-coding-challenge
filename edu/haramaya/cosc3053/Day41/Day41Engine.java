package edu.haramaya.cosc3053.Day41;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Day41Engine {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/day40_jdbc_db";
        String username = "root";
        String password = "";

        try (Connection connection =
                     DriverManager.getConnection(url, username, password)) {

            // 1. SELECT - Search for a student safely
            String selectSQL =
                    "SELECT * FROM Students WHERE full_name = ?";

            try (PreparedStatement ps =
                         connection.prepareStatement(selectSQL)) {

                ps.setString(1, "' OR '1'='1");

                try (ResultSet result = ps.executeQuery()) {
                    while (result.next()) {
                        System.out.println(
                                "Student: " + result.getString("full_name"));
                    }
                }
            }

            // 2. UPDATE - Change a student's email
            String updateSQL =
                    "UPDATE Students SET email = ? WHERE student_id = ?";

            try (PreparedStatement ps =
                         connection.prepareStatement(updateSQL)) {

                ps.setString(1, "hana2026@gmail.com");
                ps.setInt(2, 1005);

                int rowsUpdated = ps.executeUpdate();
                System.out.println("Rows updated: " + rowsUpdated);
            }

            // 3. DELETE - Remove a student
            String deleteSQL =
                    "DELETE FROM Students WHERE student_id = ?";

            try (PreparedStatement ps =
                         connection.prepareStatement(deleteSQL)) {

                ps.setInt(1, 1007);

                int rowsDeleted = ps.executeUpdate();
                System.out.println("Rows deleted: " + rowsDeleted);
            }

            System.out.println("=== DAY 41 COMPLETED SUCCESSFULLY ===");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}