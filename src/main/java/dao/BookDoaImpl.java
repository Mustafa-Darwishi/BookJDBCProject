package dao;

import java.sql.*;
import java.util.List;

import model.Book;
import model.BookGenre;
import util.DatabaseUtil;




public class BookDoaImpl implements BookDao {

    @Override
    public boolean addBook(Book book) {
        String sql = "INSERT INTO books(title, author, genre, price, published_year) VALUES  ?, ?, ?, ?, ?)";

        try{

            Connection conn = DatabaseUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getGenre().name()); // Change to String
            ps.setDouble(4, book.getPrice());
            ps.setInt(5, book.getPublishedYear());

            ps.executeUpdate();

            System.out.println("Book added successfully");


        }catch (SQLException e){
//            e.printStackTrace();
            System.out.println(e.getMessage());
        }

        return false;
    }

    @Override
    public boolean updateBook(Book book) {

        String sql = "UPDATE books SET title=?, genre=?, price=?, published_year=?, created_at=? WHERE id=?";

        try(
                Connection conn = DatabaseUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);

                ){

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getGenre().name());
            ps.setDouble(4, book.getPrice());
            ps.setInt(5, book.getPublishedYear());
            ps.setInt(6, book.getId());

            ps.executeUpdate();

            System.out.println("Book updated successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }



    @Override
    public boolean deleteBook(int id) {

        String sql = "DELETE FROM books WHERE id = ?";

        try(
                Connection conn = DatabaseUtil.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ){

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Book deleted successfully");

        }catch (Exception e){
            e.printStackTrace();
        }


        return false;
    }

    @Override
    public List<Book> getAllBooks() {
        String sql = "SELECT * FROM books";
        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery())
        {
            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                String genre = rs.getString("genre");
                double price = rs.getDouble("price");
                int publishedYear = rs.getInt("published_year");

                Book book = new Book(id, title, author, genre, price, publishedYear);
                System.out.println(book.getTitle()+" "+book.getAuthor()+" "+book.getGenre()+" "+book.getPrice()+" "+book.getPublishedYear());
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }

        return List.of();
    }


}




