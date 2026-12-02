
/*
 * Purpose: Runs the Library Management System.
 * Author: Your Name
 * Date: 02 December 2026
 */

/**
 * This class starts and executes the library program.
 */
public class Main {
    /**
     * Default constructor.
     */
    public Main() {
    }


    /**
     * Main method starts the library application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {

        // Create a library object
        Library library = new Library();

        // Create book objects
        Book book1 = new Book(101, "Red, White & Royal Blue", "Casey McQuiston.");
        Book book2 = new Book(102, "Clean Code", "Robert Martin");
        Book book3 = new Book(103, "Software Engineering", "Ian Sommerville");

        // Add books to the library
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // Display all books
        library.displayBooks();

        // Issue a book
        System.out.println("\nIssuing Book:");
        library.issueBook(101);

        // Return a book
        System.out.println("\nReturning Book:");
        library.returnBook(101);

        // Display updated book list
        library.displayBooks();
    }
}
