
import java.util.ArrayList;

/*
 * Purpose: Manages books in the library.
 * Author: Your Name
 * Date: 02 December 2026
 */

/**
 * This class manages the collection of library books.
 */
public class Library {

    private ArrayList<Book> books;

    /**
     * Creates an empty library.
     */
    public Library() {
        books = new ArrayList<>();
    }

    /**
     * Adds a new book to the library.
     *
     * @param book book object to be added
     */
    public void addBook(Book book) {
        books.add(book);
        System.out.println(book.getTitle() + " added successfully.");
    }

    /**
     * Issues a book using its ID.
     *
     * @param bookId ID of the book to issue
     * @return true if book is issued, otherwise false
     */
    public boolean issueBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId && book.isAvailable()) {

                book.setAvailable(false);
                System.out.println(book.getTitle() + " issued successfully.");
                return true;
            }
        }

        System.out.println("Book not available or invalid ID.");
        return false;
    }

    /**
     * Returns a previously issued book.
     *
     * @param bookId ID of the book to return
     * @return true if book is returned, otherwise false
     */
    public boolean returnBook(int bookId) {

        for (Book book : books) {

            if (book.getBookId() == bookId && !book.isAvailable()) {

                book.setAvailable(true);
                System.out.println(book.getTitle() + " returned successfully.");
                return true;
            }
        }

        System.out.println("Invalid ID or book was not issued.");
        return false;
    }

    /**
     * Displays all books available in the library collection.
     */
    public void displayBooks() {

        System.out.println("\nLibrary Book List");
        System.out.println("----------------------------");

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {
            System.out.println(book.getBookDetails());
        }
    }
}
