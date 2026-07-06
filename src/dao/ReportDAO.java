package dao;

import db.DBConnection;

import java.sql.*;

public class ReportDAO {

    public void totalBooks() {

        String sql = "SELECT COUNT(*) FROM books";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Total Books : " + rs.getInt(1));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

    public void totalStudents() {

        String sql = "SELECT COUNT(*) FROM students";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Total Students : " + rs.getInt(1));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

    public void totalIssuedBooks() {

        String sql = "SELECT COUNT(*) FROM issued_books WHERE status='Issued'";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Books Currently Issued : " + rs.getInt(1));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

    public void availableBooks() {

        String sql = "SELECT SUM(quantity) FROM books";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Available Books : " + rs.getInt(1));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}