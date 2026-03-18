import java.sql.*;

import service.BookService;
import java.sql.CallableStatement;
import java.util.Scanner;
import model.Book;
import model.BookGenre;
import dao.BookDao;
import java.sql.Timestamp;


public class Main {

    public static void main(String[] args) throws SQLException {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:5432/books","postgres","Admin");
        } catch (SQLException e) {
//            throw new RuntimeException(e);
        }

        BookService service = new BookService();
        try( Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                System.out.println("Choose an option: ");
                int choice;

                try {
                    choice = Integer.parseInt(scanner.nextLine());

                }catch(NumberFormatException e) {
                    System.out.println("Please enter a valid number");
                    continue;
                }

                switch (choice) {
                    case 1:
                        System.out.println("Enter the book title: ");
                        String title = scanner.nextLine();
                        System.out.println("Enter the book author: ");
                        String author = scanner.nextLine();
                        service.createBook(title,author);
                        break;

                    case 2:
                        service.showAllBooks();
                        break;

                    case 3:
                        System.out.println("Will be impl soon");
                        break;

                    case 4:
                        System.out.println("Enter the ID of the book you would like to delete: ");
                        int id = scanner.nextInt();
                        service.deleteBook(id);
                        break;

                    case 5:
                        System.out.println("Will be impl soon");
                        break;

                    case 6:
                        running = false;
                        System.out.println("Exiting application Goodbye!");
                    default:
                        System.out.println("Invalid choice");


                }

            }
        }


    }

    private static void printMenu() {
        System.out.println("--Main Menu--");
        System.out.println("1. Add a new Book");
        System.out.println("2. List All Books");
        System.out.println("3. Update a Book");
        System.out.println("4. Delete a Book");
        System.out.println("5. Exit application");

    }



}
