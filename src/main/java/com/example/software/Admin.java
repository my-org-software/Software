package com.example.software;
/**
 * Represents an administrative user in the library system.
 * <p>
 * The {@code Admin} class extends {@link Person} and inherits user
 * information such as full name, username, password, and type.
 * Admin users typically have elevated permissions within the system.
 * </p>
 */
public class Admin extends Person {
    /**
     * Creates a new {@code Admin} with the specified personal and account details.
     *
     * @param fullName the full name of the admin
     * @param userName the username used for authentication
     * @param password the password used for authentication
     * @param type     the type/category of the user (inherited from {@link Person})
     */
    public Admin(String fullName, String userName, String password,String email,Type type) {
        super(fullName, userName, password,email ,type);
    }
    /**
     * Default constructor that initializes an {@code Admin} with null fields.
     * This may be used when setting fields later through setters or deserialization.
     */
    public Admin() {
        super(null, null, null, null,Type.admin);
    }
}


