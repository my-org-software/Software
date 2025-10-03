package com.example.software;


public class Admin extends Person{
    public Admin(String fullName, String userName, String password) {
        super(fullName, userName, password, Type.admin);
    }
    public void addBook() {
        // logic: save book to database / repository
    }

    public void removeUser(User user) {
        // logic: remove from repository
    }

    public void unregisterUser(User user) {
        // only if user has no active loans or unpaid fines
    }

    public void sendReminder(User user) {
        // call ReminderService
    }
}
