package dao;

import db.DBConnection;
import model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookDAO {

    // Add Book
    public void addBook(Book book) {

        String sql = "INSERT INTO books(title, author, category, quantity) VALUES (?, ?, ?, ?)";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getCategory());
            ps.setInt(4, book.getQuantity());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("\nBook Added Successfully!");
            } else {
                System.out.println("\nFailed to Add Book.");
            }

            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View Books
    public void viewBooks() {

        String sql = "SELECT * FROM books";

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==============================");
            System.out.println("        BOOK LIST");
            System.out.println("==============================");

            while (rs.next()) {

                System.out.println("Book ID   : " + rs.getInt("book_id"));
                System.out.println("Title     : " + rs.getString("title"));
                System.out.println("Author    : " + rs.getString("author"));
                System.out.println("Category  : " + rs.getString("category"));
                System.out.println("Quantity  : " + rs.getInt("quantity"));
                System.out.println("------------------------------");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    // Update Book
public void updateBook(Book book) {

    String sql = "UPDATE books SET title=?, author=?, category=?, quantity=? WHERE book_id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, book.getTitle());
        ps.setString(2, book.getAuthor());
        ps.setString(3, book.getCategory());
        ps.setInt(4, book.getQuantity());
        ps.setInt(5, book.getBookId());

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("\nBook Updated Successfully!");
        } else {
            System.out.println("\nBook ID Not Found!");
        }

        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
// Delete Book
public void deleteBook(int bookId) {

    String sql = "DELETE FROM books WHERE book_id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, bookId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("\nBook Deleted Successfully!");
        } else {
            System.out.println("\nBook ID Not Found!");
        }

        ps.close();
        con.close();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

public void searchById(int id) {

    String sql = "SELECT * FROM books WHERE book_id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

            System.out.println("\nBook Found");
            System.out.println("-------------------------");
            System.out.println("Book ID : " + rs.getInt("book_id"));
            System.out.println("Title   : " + rs.getString("title"));
            System.out.println("Author  : " + rs.getString("author"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Quantity: " + rs.getInt("quantity"));

        } else {

            System.out.println("Book Not Found");

        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {

        e.printStackTrace();

    }
}
public void searchByTitle(String title) {

    String sql = "SELECT * FROM books WHERE title LIKE ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, "%" + title + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println("--------------------------");
            System.out.println("Book ID : " + rs.getInt("book_id"));
            System.out.println("Title   : " + rs.getString("title"));
            System.out.println("Author  : " + rs.getString("author"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Quantity: " + rs.getInt("quantity"));

        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {

        e.printStackTrace();

    }
}
public void searchByAuthor(String author) {

    String sql = "SELECT * FROM books WHERE author LIKE ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, "%" + author + "%");

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            System.out.println("--------------------------");
            System.out.println("Book ID : " + rs.getInt("book_id"));
            System.out.println("Title   : " + rs.getString("title"));
            System.out.println("Author  : " + rs.getString("author"));
            System.out.println("Category: " + rs.getString("category"));
            System.out.println("Quantity: " + rs.getInt("quantity"));

        }

        rs.close();
        ps.close();
        con.close();

    } catch (SQLException e) {

        e.printStackTrace();

    }
}

public void decreaseQuantity(int bookId) {

    String sql = "UPDATE books SET quantity = quantity - 1 WHERE book_id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, bookId);

        ps.executeUpdate();

        ps.close();
        con.close();

    } catch (SQLException e) {

        e.printStackTrace();

    }
}
public boolean studentExists(int studentId) {

    String sql = "SELECT * FROM students WHERE student_id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        return rs.next();

    } catch (SQLException e) {

        e.printStackTrace();

    }

    return false;
}
public boolean isBookAvailable(int bookId) {

    String sql = "SELECT quantity FROM books WHERE book_id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, bookId);

        ResultSet rs = ps.executeQuery();

        if(rs.next()){

            return rs.getInt("quantity") > 0;

        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}

public void increaseQuantity(int bookId) {

    String sql = "UPDATE books SET quantity = quantity + 1 WHERE book_id = ?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, bookId);

        ps.executeUpdate();

        ps.close();
        con.close();

    } catch (SQLException e) {

        e.printStackTrace();

    }
}

}