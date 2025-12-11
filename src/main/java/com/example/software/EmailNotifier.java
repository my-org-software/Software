package com.example.software;

/**
 * Observer implementation that sends email notifications to users.
 * <p>
 * This class follows the {@link Observer} interface and uses an {@link EmailSender}
 * to send emails whenever it is notified of an event.
 * </p>
 */
class EmailNotifier implements Observer {


    /**
     * The email sender instance used to send notifications.
     */
    private EmailSender emailSender = new EmailSender(); // your real email class


    /**
     * Sends an email notification to a user.
     * <p>
     * This method is called when the observer is notified of an event.
     * It sends an email to the specified user's email address with a predefined subject
     * and the provided message content.
     * </p>
     *
     * @param user    the {@link User} to notify
     * @param message the message content to send
     */
    @Override
    public void notify(User user, String message) {
        emailSender.sendEmail(user.getEmail(), "Library Notification", message);
        System.out.println("Email sent successfully");
    }

/*    public void notify(User user,Item item) {11
        emailSender.sendEmail(user.getEmail(), "Library Notification","Good news! The book: "+item.getTitle()+" you were waiting for has just been returned. Feel free to borrow it anytime.");
    }*/
}
