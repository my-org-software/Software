package com.example.software;
public class User extends Person {
    public User(String fullName, String userName, String password, Type type) {
        super(fullName, userName, password, Type.user);
    }
    public User() {

        super(null, null, null, Type.user);
    }
}
