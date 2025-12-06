package com.example.software;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a librarian who manages overdue items and notifies users.
 * <p>
 * Implements the Observer pattern by maintaining a list of {@link Observer}s
 * that are notified when a user has an overdue item.
 * </p>
 */
public class Librarian {

    /**
     * List of observers that will be notified of events (e.g., overdue items).
     */
    private List<Observer> observers = new ArrayList<>();

    /**
     * Adds an observer to the notification list.
     *
     * @param observer the {@link Observer} to add
     */
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    /**
     * Removes an observer from the notification list.
     *
     * @param observer the {@link Observer} to remove
     */
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    /**
     * Notifies all registered observers with a message for a specific user.
     *
     * @param user    the {@link User} to notify
     * @param message the message content
     */
    private void notifyObservers(User user, String message) {
        for (Observer o : observers) {
            o.notify(user, message);
        }
    }


    /**
     * Checks a list of loans for overdue items and notifies users if any are overdue.
     * <p>
     * A loan is considered overdue if it has not been returned and its due date
     * is before the current date. Observers are notified for each overdue item.
     * </p>
     *
     * @param loans a {@link List} of {@link Loan} objects to check
     */
    public void checkOverdue(List<Loan> loans) {
        for (Loan loan : loans) {
            if (!loan.isReturned() && loan.getDueDate().isBefore(LocalDate.now())) {
                loan.setOverdue(true); // add fine if not returned
                notifyObservers(loan.getUser(), "Your book '" + loan.getItem().getTitle() + "' is overdue!");
            }
        }
    }
}
