package com.example.software;

import javax.print.DocFlavor;
import java.util.ResourceBundle;

enum Type{
    admin,user,
}
abstract class Person {
    private String fullName;
    private String userName;
    private String password;
    private Type type;
    private String email;

    public Person(String fullName, String userName, String password, Type type) {
        this.fullName = fullName;
        this.userName = userName;
        this.password = password;
        this.type = type;
    }

    public String getFullName() {
        return fullName;
    }

    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public Type getType() {
        return type;
    }
    public String getEmail() {
        return email;
    }

}
