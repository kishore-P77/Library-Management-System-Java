package dao;

import db.DBConnection;
import model.IssueBook;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IssueBookDAO {

    // ================= ISSUE BOOK =================

    public void issueBook(IssueBook issue) {

        String sql = "INSERT INTO issued_books(book_id, student_id, issue_date, due_date, status) VALUES(?,?,?,?,?)";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, issue.getBookId());
            ps.setInt(2, issue.getStudentId());
            ps.setDate(3, Date.valueOf(issue.getIssueDate()));
            ps.setDate(4, Date.valueOf(issue.getDueDate()));
            ps.setString(5, issue.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nBook Issued Successfully!");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

    // ================= GET BOOK ID =================

    public int getBookId(int issueId) {

        String sql = "SELECT book_id FROM issued_books WHERE issue_id=?";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, issueId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int bookId = rs.getInt("book_id");

                rs.close();
                ps.close();
                con.close();

                return bookId;
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return -1;
    }

    // ================= RETURN BOOK WITH FINE =================

    public void returnBook(int issueId) {

        try {

            Connection con = DBConnection.getConnection();

            // Get Due Date
            String selectSql = "SELECT due_date FROM issued_books WHERE issue_id=?";

            PreparedStatement ps1 = con.prepareStatement(selectSql);

            ps1.setInt(1, issueId);

            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {

                System.out.println("Issue ID Not Found.");

                rs.close();
                ps1.close();
                con.close();

                return;
            }

            LocalDate dueDate = rs.getDate("due_date").toLocalDate();

            LocalDate returnDate = LocalDate.now();

            long lateDays = ChronoUnit.DAYS.between(dueDate, returnDate);

            if (lateDays < 0) {
                lateDays = 0;
            }

            double fine = lateDays * 5;

            String updateSql =
                    "UPDATE issued_books SET return_date=?, status='Returned', fine=? WHERE issue_id=?";

            PreparedStatement ps2 = con.prepareStatement(updateSql);

            ps2.setDate(1, Date.valueOf(returnDate));
            ps2.setDouble(2, fine);
            ps2.setInt(3, issueId);

            int rows = ps2.executeUpdate();

            if (rows > 0) {

                System.out.println("\n========== RETURN BOOK ==========");

                System.out.println("Due Date      : " + dueDate);
                System.out.println("Return Date   : " + returnDate);
                System.out.println("Late Days     : " + lateDays);
                System.out.println("Fine        : Rs." + fine);

                System.out.println("\nBook Returned Successfully!");

            } else {

                System.out.println("Issue ID Not Found.");

            }

            rs.close();
            ps1.close();
            ps2.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

    // ================= VIEW ISSUED BOOKS =================

    public void viewIssuedBooks() {

        String sql =
                "SELECT i.issue_id, b.title, s.name, " +
                "i.issue_date, i.due_date, i.return_date, i.fine, i.status " +
                "FROM issued_books i " +
                "JOIN books b ON i.book_id = b.book_id " +
                "JOIN students s ON i.student_id = s.student_id";

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n=========== ISSUED BOOKS ===========");

            while (rs.next()) {

                System.out.println("-----------------------------------");

                System.out.println("Issue ID    : " + rs.getInt("issue_id"));
                System.out.println("Book        : " + rs.getString("title"));
                System.out.println("Student     : " + rs.getString("name"));
                System.out.println("Issue Date  : " + rs.getDate("issue_date"));
                System.out.println("Due Date    : " + rs.getDate("due_date"));
                System.out.println("Return Date : " + rs.getDate("return_date"));
                System.out.println("Fine        : Rs." + rs.getDouble("fine"));        
                System.out.println("Status      : " + rs.getString("status"));

            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

}