package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public boolean createStudent(Student student) {

        String sql = "INSERT INTO student (id,name,department) VALUES (?,?,?)";
        try(    Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)  ) {

            ps.setInt(1,student.getId());
            ps.setString(2, student.getName());
            ps.setString(3, student.getDepartment());
            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Insert Error: " + e.getMessage() + Colors.BG_RED);
            return false;
        }
    }

    public List<Student> viewStudent() {

        List<Student> students = new ArrayList<Student>();
        String sql = "SELECT * FROM student";
        try(
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {
            while(rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String department = rs.getString("department");
                Student student = new Student(id,name,department);
                students.add(student);
            }
        } catch (SQLException e) {
            System.out.println("View Error: " + e.getMessage() + Colors.BG_RED);
        }
        return students;
    }

    public Student searchStudent(int id) {
        String sql = "SELECT * FROM student WHERE id = ?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()) {
                    return new Student(rs.getInt("id"),rs.getString("name"),rs.getString("department"));
                }
            }
        } catch (SQLException e) {
            System.out.println("Search Error: " + e.getMessage() + Colors.BG_RED);
        }
        return null;
    }


    public boolean updateStudent(Student student) {

        String sql = "UPDATE student SET name = ?, department = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getDepartment());
            ps.setInt(3, student.getId());

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Update Error: " + e.getMessage() + Colors.BG_RED);
            return false;
        }
    }


    public boolean deleteStudent(int id) {

        String sql = "DELETE FROM student WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            System.out.println("Delete Error: " + e.getMessage() + Colors.BG_RED);
            return false;
        }
    }
}
