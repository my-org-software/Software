package com.example.software;

/**
 * Represents a regular user in the library system.
 * <p>
 * Extends the abstract {@link Person} class and sets the type to {@link Type#user}.
 * Users can borrow items and receive notifications via the system.
 * </p>
 */
public class User extends Person {
    private double balance;
    private UserStatus status;
    /**
     * Constructs a new user with the specified details.
     *
     * @param fullName the full name of the user
     * @param userName the username for login
     * @param password the password for login
     * @param type     the type of person (always {@link Type#user})
     */
    public User(String fullName, String userName, String password,String email ,Type type) {
        super(fullName, userName, password,email ,Type.user);
        this.balance = 0;
        status = UserStatus.INACTIVE;
    }

    /**
     * Constructs an empty user with null fields.
     * Type is set to {@link Type#user}.
     */
    public User() {
        super(null, null, null, null,Type.user);
        balance = 0;
    }

    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public UserStatus getStatus() {
        return status;
    }
    public void setStatus(UserStatus status) {
        this.status = status;
    }

}
