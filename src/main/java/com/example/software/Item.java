package com.example.software;

import java.time.LocalDate;

/**
 * Represents the borrowing status of an {@link Item}.
 */
enum Status {
    /** Item is currently not borrowed. */
    Not_borrowed,
    /** Item is currently borrowed. */
    borrowed
}

/**
 * Represents the category of a library {@link Item}.
 */
enum Category {
    /** The item is a book. */
    Book,
    /** The item is a CD. */
    CD,
}

/**
 * Abstract class representing a generic item in the library.
 * <p>
 * Provides common properties and methods for books, CDs, or any other borrowable items.
 * Subclasses must implement methods for borrow duration, fine calculation, and due days.
 * </p>
 */
public abstract class Item {
    /** Title of the item. */
    protected String title;
    /** Borrowing status of the item. */
    protected Status status;
    /** Due date when the item should be returned. */
    protected LocalDate dueDate;
    /** Category of the item (e.g., Book, CD). */
    protected Category category;
    /** ISBN identifier of the item. */
    private String isbn;

    /**
     * Constructs a new Item with a title and ISBN.
     * <p>
     * Initializes the status to {@link Status#Not_borrowed}.
     * </p>
     *
     * @param title the title of the item
     * @param isbn  the ISBN of the item
     */
    public Item(String title, String isbn) {
        this.isbn = isbn;
        this.title = title;
        this.status = Status.Not_borrowed;
    }

    /**
     * Returns the ISBN of the item.
     *
     * @return the ISBN as a String
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Sets the ISBN of the item.
     *
     * @param isbn the new ISBN
     */
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }


    /**
     * Returns the borrow duration for this item in days.
     *
     * @return the number of days the item can be borrowed
     */
    public abstract int getBorrowDuration();

    /**
     * Marks the item as borrowed and sets the due date based on borrow duration.
     */
    public void borrow() {
        this.status = Status.borrowed;
        this.dueDate = LocalDate.now().plusDays(getBorrowDuration());
    }

    /**
     * Sets the due date of the item.
     *
     * @param dueDate the due date to set
     */
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
    /**
     * Marks the item as borrowed.
     *
     * @param borrowed whether the item is borrowed (always sets status to borrowed)
     */
    public void setBorrowed(boolean borrowed) {
        this.status = Status.borrowed;
    }
    /**
     * Marks the item as returned and clears the due date.
     */
    public void returnItem() {
        this.status = Status.Not_borrowed;
        this.dueDate = null;
    }

    /**
     * Returns the title of the item.
     *
     * @return the title as a String
     */
    public String getTitle() {
        return title;
    }

    /**
     * Sets the title of the item.
     *
     * @param title the new title
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Checks if the item is currently borrowed.
     *
     * @return {@code true} if borrowed, {@code false} otherwise
     */
    public boolean isBorrowed() {
        return this.status == Status.borrowed;
    }

    /**
     * Returns the due date of the item.
     *
     * @return the due date as {@link LocalDate}, or {@code null} if not borrowed
     */
    public LocalDate getDueDate() {
        return dueDate;
    }

    /**
     * Returns the borrowing status of the item.
     *
     * @return the {@link Status} of the item
     */
    public Status getStatus() {
        return status;
    }

    /**
     * Sets the borrowing status of the item.
     *
     * @param status the new status
     */
    public void setStatus(Status status) {
        this.status = status;
    }

    /**
     * Calculates the fine for overdue days.
     *
     * @param overDueDays number of overdue days
     * @return the fine amount as a double
     */
    public abstract double claculateFine(int overDueDays);

    /**
     * Returns the category of the item.
     *
     * @return the {@link Category} of the item
     */
    public Category getCategory() {
        return category;
    }

    /**
     * Returns the total number of days the item is due for.
     *
     * @return the number of due days
     */
    public abstract int getDueDays();

    @Override
    public String toString() {
        return "Item{" +
                "title='" + getTitle() + '\'' +
                ", Category='" +  category+ '\'' +
                '}';
    }
}
