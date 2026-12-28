import java.util.ArrayList;
import java.util.Scanner;

// 1. ABSTRACTION
abstract class LibraryItem {

    private int id;
    private String name;
    private String author;

    // Constructor
    LibraryItem(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
    }

    // 2. ENCAPSULATION
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getAuthor() {
        return author;
    }

    // Abstract method
    abstract void display();
}

// 3. INHERITANCE
class Book extends LibraryItem {

    private boolean issued;

    Book(int id, String name, String author) {
        super(id, name, author);
        issued = false;
    }

    // 4. POLYMORPHISM
    @Override
    void display() {
        System.out.println("Book ID: " + getId());
        System.out.println("Book Name: " + getName());
        System.out.println("Author: " + getAuthor());

        if (issued) {
            System.out.println("Status: Issued");
        } else {
            System.out.println("Status: Available");
        }

        System.out.println("----------------------");
    }

    public boolean isIssued() {
        return issued;
    }

    public void issue() {
        issued = true;
    }

    public void returnBook() {
        issued = false;
    }
}

// Library Management
public class Library_Management {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Book> books = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Available Books");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    issueBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    availableBooks();
                    break;

                case 7:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Add Book
    static void addBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Book b : books) {
            if (b.getId() == id) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        Book b = new Book(id, name, author);

        books.add(b);

        System.out.println("Book Added Successfully!");
    }

    // View Books
    static void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Found!");
            return;
        }

        for (Book b : books) {
            b.display();
        }
    }

    // Search Book
    static void searchBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (Book b : books) {

            if (b.getId() == id) {
                b.display();
                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Issue Book
    static void issueBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (Book b : books) {

            if (b.getId() == id) {

                if (b.isIssued()) {
                    System.out.println("Book Already Issued!");
                } else {
                    b.issue();
                    System.out.println("Book Issued Successfully!");
                }

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Return Book
    static void returnBook() {

        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        for (Book b : books) {

            if (b.getId() == id) {

                if (!b.isIssued()) {
                    System.out.println("Book Was Not Issued!");
                } else {
                    b.returnBook();
                    System.out.println("Book Returned Successfully!");
                }

                return;
            }
        }

        System.out.println("Book Not Found!");
    }

    // Available Books
    static void availableBooks() {

        boolean found = false;

        for (Book b : books) {

            if (!b.isIssued()) {
                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Available Books!");
        }
    }
}