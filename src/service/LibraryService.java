package service;

import java.sql.*;
import model.Book;

public class LibraryService {
    private Connection conn;

    public LibraryService() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/librarydb";
        String user = "root"; // change to your MySQL username
        String password = "root@123"; // change to your MySQL password
        conn = DriverManager.getConnection(url, user, password);
    }

    public void addBook(String title, String author) throws SQLException {
        String query = "INSERT INTO books (title, author, isIssued) VALUES (?, ?, false)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, title);
        ps.setString(2, author);
        ps.executeUpdate();
        System.out.println("Book added successfully!");
    }

    public void issueBook(int bookId) throws SQLException {
        String query = "UPDATE books SET isIssued = true WHERE id = ? AND isIssued = false";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, bookId);
        int rows = ps.executeUpdate();
        if (rows > 0) {
            System.out.println("Book issued successfully!");
        } else {
            System.out.println("Book not available!");
        }
    }

    public void returnBook(int bookId) throws SQLException {
        String query = "UPDATE books SET isIssued = false WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, bookId);
        ps.executeUpdate();
        System.out.println("Book returned successfully!");
    }

    public void listBooks() throws SQLException {
        String query = "SELECT * FROM books";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(query);
        while (rs.next()) {
            Book book = new Book(
                rs.getInt("id"),
                rs.getString("title"),
                rs.getString("author"),
                rs.getBoolean("isIssued")
            );
            System.out.println(book);
        }
    }
}
