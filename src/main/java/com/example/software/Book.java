package com.example.software;

/**
 * Represents a Book item in the library system.
 * <p>
 * Extends the {@link Item} class and adds an author property.
 * Provides specific implementations for borrow duration, fine calculation, and due days.
 * </p>
 */
public class Book extends Item{
    /**
     * Author of the book.
     */
    private String author;

    /**
     * Constructs a new Book with the specified title, author, and ISBN.
     * <p>
     * Sets the category to {@link Category#Book}.
     * </p>
     *
     * @param title  the title of the book
     * @param author the author of the book
     * @param isbn   the ISBN of the book
     */
    public Book(String title , String author, String isbn) {
        super(title,isbn);
        this.author = author;
        category = Category.Book;
    }

    /**
     * Returns the borrow duration in weeks for a book.
     *
     * @return the number of weeks a book can be borrowed (3 weeks)
     */
    @Override
    public int getBorrowDuration() {
        return 28;
    }

    /**
     * Calculates the fine for overdue days for this book.
     *
     * @param overDueDays the number of days the book is overdue
     * @return the fine amount (10 per overdue day)
     */
    @Override
    public double claculateFine(int overDueDays){
        return overDueDays*10;
    }

    /**
     * Returns the total number of days before a book is due.
     *
     * @return the due days (28 days)
     */
    @Override
    public int getDueDays() {
        return 28;
    }


    /**
     * Returns the author of the book.
     *
     * @return the book's author
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Sets the author of the book.
     *
     * @param author the new author name
     */
    public void setAuthor(String author) {
        this.author = author;
    }


    /**
     * Returns a string representation of the book.
     *
     * @return a string containing title, author, and due days
     */
    @Override
    public String toString() {
        return "Book{" +
                "title='" + getTitle() + '\'' +
                ", author='" + author + '\'' +
                ", dueDays=" + getDueDays() +
                '}';
    }

}
