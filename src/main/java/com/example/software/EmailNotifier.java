package com.example.software;

class EmailNotifier implements Observer {

    private EmailSender emailSender = new EmailSender(); // your real email class

    @Override
    public void notify(User user, String message) {
        emailSender.sendEmail(user.getEmail(), "Library Notification", message);
    }
}
