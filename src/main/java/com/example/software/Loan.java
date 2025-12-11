package com.example.software;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Represents a loan of a library item to a user.
 * <p>
 * Tracks the borrowed item, user, return status, overdue status, and fine calculation.
 * Provides methods to retrieve loan details, due dates, and overdue information.
 * </p>
 */
public class Loan {
    /** The item that is borrowed. */
    private Item item;

    /** The user who borrowed the item. */
    private User user;

    /** Whether the item has been returned. */
    private boolean returned;

    /** Whether the loan is overdue. */
    private boolean overdue;

    /** Service used to calculate fines for this loan. */
    private final FineService fineService = new FineService();

    /**
     * Constructs a new Loan for a given user and item.
     * <p>
     * Marks the item as borrowed and initializes return and overdue status.
     * </p>
     *
     * @param user the {@link User} borrowing the item
     * @param item the {@link Item} being borrowed
     */
    public Loan(User user, Item item) {
        this.user = user;
        this.item = item;
        this.returned = false;// ما بتلزمنا  !!!!!!!!!
        this.overdue = false;
        item.borrow();
        user.setStatus(UserStatus.ACTIVE);

    }



    /**
     * Sets whether the loan is overdue.
     *
     * @param overdue {@code true} if the loan is overdue, {@code false} otherwise
     */
    public void setOverdue(boolean overdue) {
        this.overdue = overdue;
    }

    /**
     * Returns whether the loan is overdue.
     *
     * @return {@code true} if overdue, {@code false} otherwise
     */
    public boolean getOverdue() {
        return this.overdue;
    }

    public boolean isLate() {
        LocalDate now = LocalDate.now();
        LocalDate dateItem = item.getDueDate();
        return now.isAfter(dateItem);
    }

    /**
     * Returns the category of the borrowed item.
     *
     * @return the {@link Category} of the item
     */
    public Category getType() {
        return this.item.getCategory();
    }

    /**
     * Returns the borrowed item.
     *
     * @return the {@link Item} being borrowed
     */
    public Item getItem() {
        return item;
    }

    /**
     * Returns the user who borrowed the item.
     *
     * @return the {@link User} who borrowed the item
     */
    public User getUser() {
        return user;
    }

    /**
     * Returns whether the item has been returned.
     *
     * @return {@code true} if returned, {@code false} otherwise
     */
    public boolean isReturned() {
        return returned;
    }

    /**
     * Sets the returned status of the loan.
     *
     * @param returned {@code true} if the item is returned, {@code false} otherwise
     */
    public void setReturned(boolean returned) {
        this.returned = returned;
    }

/*    *//**
     * Returns a string representation of the loan details.
     *
     * @return a formatted string containing user, item, borrow date, due date, return status, and overdue days
     *//*
    @Override
    public String toString() {
        return "Loan Details {" +
                "\n  User: " + (user != null ? user.getFullName() : "Unknown") +
                "\n  Item: " + (item != null ? item.getTitle() : "Unknown") +
                "\n  Borrow Date: " + getBorrowDate() +
                "\n  Due Date: " + getDueDate() +
                "\n  Returned: " + (returned ? "Yes" : "No") +
                "\n  Overdue Days: " + getRemiringLoan() +
                "\n}";
    }*/

    /**
     * Returns the title of the borrowed item.
     *
     * @return the item's title, or empty string if item is null
     */
    public String getTitle() {
        return item != null ? item.getTitle() : "";
    }

    /**
     * Placeholder for ISBN. Currently returns a placeholder string.
     *
     * @return placeholder ISBN string
     */
    public String getIsbn() {
        return item.getIsbn();
    }

    /**
     * Returns the borrow date of the item.
     *
     * @return the borrow date as {@link LocalDate}
     */
    public LocalDate getBorrowDate() {
        return this.item.dueDate.minusDays(28);
    }

    /**
     * Returns the due date of the item.
     *
     * @return the due date as {@link LocalDate}
     */
    public LocalDate getDueDate() {
        return item.getDueDate();
    }

    /**
     * Returns the remaining loan period in days.
     *
     * @return number of days remaining as a String
     */
    public String getRemiringLoan() {
        long days = ChronoUnit.DAYS.between(LocalDate.now(), this.item.getDueDate());
        return String.valueOf(days);
    }

    /**
     * Returns the category of the item as a string.
     *
     * @return category name
     */
    public String getCategory() {
        return this.item.getCategory().toString();
    }

    /**
     * Computes the fine for this loan based on item type.
     * <p>
     * Uses {@link BookFineStrategy} for books and {@link CDFineStrategy} for CDs.
     * </p>
     *
     * @return the fine amount as a String
     */
    public String getFine() {
        if (this.getItem() instanceof Book) {
            fineService.setStrategy(new BookFineStrategy());
        } else if (this.getItem() instanceof CD) {
            fineService.setStrategy(new CDFineStrategy());
        } else {
            return ""+0.0;
        }
        return ""+fineService.computeFine(this);
    }


}
