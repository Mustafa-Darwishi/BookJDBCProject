package dao;
import model.Book;
import java.util.List;


public interface BookDao {

    public boolean addBook(Book book);


   public  boolean updateBook(Book book);


   public  boolean deleteBook(int id);


    public List<Book> getAllBooks();
}
