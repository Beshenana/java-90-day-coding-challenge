package edu.haramaya.cosc3053.Day43;
import edu.haramaya.cosc3053.Day42.Student;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentMapper {

     public static Student mapRow(ResultSet rs) throws SQLException {

        int id = rs.getInt("student_id");
        String name = rs.getString("full_name");
        String email = rs.getString("email");

        return new Student(id, name, email);
    }
    
}
