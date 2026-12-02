/*
 * Purpose: Stores book information.
 * Author: Your Name
 * Date: 02 December 2026
 */

/**
 * This class represents a book in the library.
 */
public class Book {

    private int bookId;
    private String title;
    private String author;
    private boolean available;

    /**
     * Creates a book with its details.
     *
     * @param bookId unique ID of the book
     * @param title title of the book
     * @param author author of the book
     */
    public Book(int bookId, String title, String author) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    /**
     * Returns the book ID.
     *
     * @return book ID
     */
    public int getBookId() {
        return bookId;
    }

    /**
     * Returns the book title.
     *
     * @return book title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the book author.
     *
     * @return book author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Checks whether the book is available.
     *
     * @return true if book is available, otherwise false
     */
    public boolean isAvailable() {
        return available;
    }

    /**
     * Updates the availability of the book.
     *
     * @param available new availability status
     */
    public void setAvailable(boolean available) {
        this.available = available;
    }

    /**
     * Displays book information.
     *
     * @return formatted book details
     */
    public String getBookDetails() {
        return "ID: " + bookId
                + ", Title: " + title
                + ", Author: " + author
                + ", Available: " + available;
    }
}
