package dao;

import db.DBConnection;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class StudentDAO {

    public void addStudent(Student student) {

        String sql = "INSERT INTO students(name, department, year, phone) VALUES (?, ?, ?, ?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setString(2, student.getDepartment());
            ps.setInt(3, student.getYear());
            ps.setString(4, student.getPhone());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Added Successfully!");
            } else {
                System.out.println("Failed to Add Student.");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public boolean studentExists(int studentId){

    String sql="SELECT * FROM students WHERE student_id=?";

    try{

        Connection con=DBConnection.getConnection();

        PreparedStatement ps=con.prepareStatement(sql);

        ps.setInt(1,studentId);

        ResultSet rs=ps.executeQuery();

        return rs.next();

    }catch(SQLException e){

        e.printStackTrace();

    }

    return false;

}

public void viewStudents() {

    String sql = "SELECT * FROM students";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        System.out.println("\n========== STUDENT LIST ==========");

        while (rs.next()) {

            System.out.println("Student ID : " + rs.getInt("student_id"));
            System.out.println("Name       : " + rs.getString("name"));
            System.out.println("Department : " + rs.getString("department"));
            System.out.println("Year       : " + rs.getInt("year"));
            System.out.println("Phone      : " + rs.getString("phone"));
            System.out.println("-------------------------------------");
        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
public void updateStudent(Student student) {

    String sql = "UPDATE students SET name=?, department=?, year=?, phone=? WHERE student_id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, student.getName());
        ps.setString(2, student.getDepartment());
        ps.setInt(3, student.getYear());
        ps.setString(4, student.getPhone());
        ps.setInt(5, student.getStudentId());

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student Updated Successfully!");
        } else {
            System.out.println("Student ID Not Found!");
        }

        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
public void deleteStudent(int studentId) {

    String sql = "DELETE FROM students WHERE student_id=?";

    try {

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, studentId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Student Deleted Successfully!");
        } else {
            System.out.println("Student ID Not Found!");
        }

        ps.close();
        con.close();

    } catch (java.sql.SQLIntegrityConstraintViolationException e) {

        System.out.println("Cannot delete student because the student has issued books.");

    } catch (SQLException e) {

        e.printStackTrace();
    }
}
public void searchStudent(int studentId) {

    String sql = "SELECT * FROM students WHERE student_id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\n========== STUDENT ==========");

            System.out.println("ID         : " + rs.getInt("student_id"));
            System.out.println("Name       : " + rs.getString("name"));
            System.out.println("Department : " + rs.getString("department"));
            System.out.println("Year       : " + rs.getInt("year"));
            System.out.println("Phone      : " + rs.getString("phone"));

        } else {

            System.out.println("Student Not Found!");

        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
}