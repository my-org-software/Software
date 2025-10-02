package com.example.software;

import java.io.IOException;

public class Admin {
    private String fullName;
    private String userName;
    private String password;
    public Admin(String fullName, String userName, String password) {
        this.fullName = fullName;
        this.userName = userName;
        this.password = password;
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
}
