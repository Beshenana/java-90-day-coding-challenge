package edu.haramaya.cosc3053.Day43;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import edu.haramaya.cosc3053.Day42.Student;


public class Day43Engine {
    
     void main() {
        
        String url = "jdbc:mysql://localhost:3306/day40_jdbc_db";
String username = "root";
String password = "";

String sql = "SELECT * FROM Students";

try (Connection connection =
        DriverManager.getConnection(url, username, password);

     PreparedStatement ps = connection.prepareStatement(sql);

     ResultSet rs = ps.executeQuery()) {

    while (rs.next()) {

        Student student = StudentMapper.mapRow(rs);

        System.out.println(student);
    }

} catch (SQLException e) {
    System.out.println("Database error: " + e.getMessage());
}
   System.out.println("=== DAY 43: RESULTSET PROCESSING & ENTITY MAPPING ==="); 
   System.out.println("Execution Completed Successfully.");
   
    }
}
