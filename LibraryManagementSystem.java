import java.util.ArrayList;
import java.util.Scanner;
class Book {
    private String title;
    private String author;
    private String isbn;
    public Book(String title, String author, String isbn) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }
     public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public String getIsbn() {
        return isbn;
    }
    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + ", ISBN: " + isbn;
    }
}
public class LibraryManagementSystem {
    private ArrayList<Book> books;
    private Scanner scanner;
    public LibraryManagementSystem() {
        books = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    public void addBook() {
        System.out.print("Enter Book Title: ");
        String title = scanner.nextLine();
        System.out.print("Enter Book Author: ");
        String author = scanner.nextLine();
        System.out.print("Enter Book ISBN: ");
        String isbn = scanner.nextLine();
         Book newBook = new Book(title, author, isbn);
        books.add(newBook);
        System.out.println("Book added successfully!\n");
    }
     public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available in the library.\n");
            return;
        }
         System.out.println("Books in Library:");
        for (Book book : books) {
            System.out.println(book);
        }
        System.out.println();
    }
    public void searchBook() {
        System.out.print("Enter title or author to search: ");
        String keyword = scanner.nextLine().toLowerCase();
        boolean found = false;
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword) ||
                book.getAuthor().toLowerCase().contains(keyword)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No matching books found.\n");
        } else {
            System.out.println();
        }
    }
     public void start() {
        while (true) {
            System.out.println("====== Library Management System ======");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
             String choice = scanner.nextLine();
            System.out.println();
             switch (choice) {
                case "1" -> addBook();
                case "2" -> viewBooks();
                case "3" -> searchBook();
                case "4" -> {
                    System.out.println("Exiting... Thank you!");
                    return;
                }
                default -> System.out.println("Invalid choice! Please try again.\n");
            }
        }
    }
    public static void main(String[] args) {
        LibraryManagementSystem app = new LibraryManagementSystem();
        app.start();
    }
}

