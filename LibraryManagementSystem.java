class Book {
    // Static variable shared across all books
    static String libraryName = "City Central Library";

    // Final variable for unique book identifier
    final String isbn;

    // Instance variables
    String title;
    String author;

    // Constructor using 'this' keyword
    public Book(String title, String author, String isbn) {
        this.title = title;  // 'this' differentiates instance variable from parameter
        this.author = author;
        this.isbn = isbn;    // final variable initialized here
    }

    // Static method to display library name
    static void displayLibraryName() {
        System.out.println("Library Name: " + libraryName);
    }

    // Method to display book details
    void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {

        // Display the library name
        Book.displayLibraryName();

        // Creating book objects
        Book b1 = new Book("Java Programming", "John Doe", "ISBN-001");
        Book b2 = new Book("Data Structures", "Jane Smith", "ISBN-002");

        // Using instanceof to check before displaying details
        if (b1 instanceof Book) {
            System.out.println("\nBook 1 Details:");
            b1.displayDetails();
        }

        if (b2 instanceof Book) {
            System.out.println("\nBook 2 Details:");
            b2.displayDetails();
        }
    }
}
