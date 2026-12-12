
package edu.haramaya.cosc3053.Day40;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Day40Engine {

    public static void main(String[] args) {

        // TODO 40.1: Initialize JDBC components
        String url = "jdbc:mysql://localhost:3306/day40_jdbc_db";
        String username = "root";
        String password = "";

        System.out.println("=== DAY 40: JDBC DRIVER MANAGEMENT & DRIVERMANAGER CONNECTIONS ===");

        try {
            // Verify that the MySQL driver is registered
            Driver driver = DriverManager.getDriver(url);

            if (driver == null) {
                throw new SQLException("JDBC driver not found!");
            }

            // TODO 40.2: Establish and validate the connection
            try (Connection connection =
                    DriverManager.getConnection(url, username, password)) {

                if (!connection.isValid(2)) {
                    throw new SQLException("Database connection is invalid!");
                }
            }

            // TODO 40.3: Output confirmation results
            System.out.println("Execution Completed Successfully.");

        } catch (SQLException e) {
            System.out.println("Execution Failed: " + e.getMessage());
        }
    }
}
