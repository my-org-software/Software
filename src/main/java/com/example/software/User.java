package com.example.software;

public class User extends Person {
    public User(String fullName, String userName, String password) {
        super(fullName,userName,password,Type.user);
    }
}
