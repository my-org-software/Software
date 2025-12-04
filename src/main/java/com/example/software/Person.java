package com.example.software;

import javax.print.DocFlavor;
import java.util.ResourceBundle;

/**
 * Enum representing the type of a person in the library system.
 */
enum Type {
    /** Administrator type with full privileges. */
    admin,

    /** Regular user type with limited privileges. */
    user,
}

/**
 * Abstract class representing a person in the library system.
 * <p>
 * Stores personal information such as full name, username, password, type, and email.
 * Extended by {@link Admin} and {@link User} classes.
 * </p>
 */
abstract class Person {
    /** Full name of the person. */
    private String fullName;

    /** Username used for login. */
    private String userName;

    /** Password used for login. */
    private String password;

    /** Type of the person (admin or user). */
    private Type type;

    /** Email address of the person (used for notifications). */
    private String email;

    /**
     * Constructs a Person object with the given details.
     *
     * @param fullName full name of the person
     * @param userName username for login
     * @param password password for login
     * @param type     type of the person ({@link Type})
     */
    public Person(String fullName, String userName, String password,String email ,Type type) {
        this.fullName = fullName;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.type = type;
    }

    /**
     * Returns the full name of the person.
     *
     * @return full name
     */
    public String getFullName() {
        return fullName;
    }

    /**
     * Returns the username of the person.
     *
     * @return username
     */
    public String getUserName() {
        return userName;
    }

    /**
     * Returns the password of the person.
     *
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Returns the type of the person (admin or user).
     *
     * @return type
     */
    public Type getType() {
        return type;
    }

    /**
     * Returns the email address of the person.
     *
     * @return email
     */
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
