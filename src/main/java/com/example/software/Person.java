package com.example.software;

enum Type{
    admin,user,
}
abstract class Person {
    private String fullName;
    private String userName;
    private String password;
    private Type type;

    public String getFullName() {
        return fullName;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }
}
