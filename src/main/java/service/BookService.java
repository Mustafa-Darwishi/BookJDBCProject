package service;

import dao.BookDao;
import dao.BookDoaImpl;
import model.Book;
import model.BookGenre;

import java.util.List;

public class BookService {
    private final BookDao bookDao;
    public BookService() {
        this.bookDao = new BookDoaImpl();
    }


    public void showAllBooks() {
        List<Book> books = bookDao.getAllBooks();

        if (books.isEmpty()) {
            System.out.println("No books found, Add one to get started");

        }else  {
            System.out.println("Your book list");
            for (Book book : books) {
                System.out.println(book.toString());
            }

            System.out.println("---------------\n");
        }
    }

    public void createBook(String title, String author, BookGenre genre, double price, int publishedYear){
        if (title == null || title.trim().isEmpty()){
            System.out.println("Title cannot be empty");
            return;
        }
        Book newBook = new Book(title, author, genre, price, publishedYear);
        boolean success = bookDao.addBook(newBook);

        if (success){
            System.out.println("Book added successfully");

        }else  {
            System.err.println("Error adding book");
        }
    }

    public void updateBook(int id, String title, String author, BookGenre genre, double price, int publishedYear){
        if (title == null || title.trim().isEmpty()){
            System.err.println("Title cannot be empty");
            return;
        }

        Book bookUpdate = new Book();
        bookUpdate.setId(id);
        bookUpdate.setTitle(title);
        bookUpdate.setAuthor(author);
        bookUpdate.setGenre(genre);
        bookUpdate.setPrice(price);
        bookUpdate.setPublishedYear(publishedYear);

        boolean success = bookDao.updateBook(bookUpdate);

        if (success){
            System.out.println("Book updated successfully");

        }else   {
            System.err.println("Error updating book");
        }

    }

    public void deleteBook(int id){
        boolean success = bookDao.deleteBook(id);
        if (success){
            System.out.println("Book deleted successfully");

        }else   {
            System.err.println("Error deleting book");
        }
    }

    public void createBook(String title, String author) {
    }
}
