package com.example.software;

/**
 * Observer interface for receiving notifications from subjects.
 * <p>
 * Part of the Observer design pattern implementation for the library system.
 * Observers (e.g., {@link EmailNotifier}) implement this interface to receive
 * notifications about events such as overdue items.
 * </p>
 */
interface Observer {

    /**
     * Notifies the observer with a message for a specific user.
     *
     * @param user    the {@link User} associated with the event
     * @param message the notification message
     */
    void notify(User user, String message);
}
