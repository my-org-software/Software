package com.example.software;

import java.time.LocalDate;

/**
 * Represents a fine issued to a user for overdue books in the library system.
 * <p>
 * Contains information about the user, the associated book, overdue days, issue date,
 * amount due, and payment status.
 * </p>
 */
public class Fine {
    /**
     * The user who owes the fine.
     */
    private User user;

    /**
     * The total fine amount.
     */
    private double amount;

    /**
     * The book associated with this fine.
     */
    private Book book;

    /**
     * The number of overdue days as a string (can be formatted for display purposes).
     */
    private String daysOverdue;

    /**
     * The date when the fine was issued.
     */
    private LocalDate issueDate;

    /**
     * Indicates whether the fine has been paid.
     */
    private boolean paid;//حالة الدفع

    /**
     * Constructs a new Fine object.
     *
     * @param user        the {@link User} who owes the fine
     * @param amount      the fine amount
     * @param book        the {@link Book} associated with the fine
     * @param daysOverdue the number of overdue days
     * @param issueDate   the date the fine was issued
     * @param paid        the payment status of the fine
     */
    public Fine(User user, double amount, Book book, String daysOverdue, LocalDate issueDate, boolean paid) {
        this.user = user;
        this.amount = amount;
        this.book = book;
        this.daysOverdue = daysOverdue;
        this.issueDate = issueDate;
        this.paid = paid;
    }

    /**
     * Adds a value to the fine amount.
     *
     * @param value the amount to add
     */
    public void addAmount(double value) {
        amount += value;
    }

    /**
     * Pays part or all of the fine.
     * <p>
     * Reduces the fine amount by the specified value. If the resulting amount
     * is less than zero, it is reset to zero.
     * </p>
     *
     * @param value the payment amount
     */
    public void pay(double value) {
        amount -= value;
        if (amount < 0) amount = 0;
    }

    /**
     * Returns the current fine amount.
     *
     * @return the fine amount as a double
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Returns the user associated with this fine.
     *
     * @return the {@link User} who owes the fine
     */
    public User getUser() {
        return user;
    }
}
