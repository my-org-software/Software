package com.example.software;

public class Admin extends Person {
    public Admin(String fullName, String userName, String password, Type type) {
        super(fullName, userName, password, type);
    }
    public Admin() {
        super(null, null, null, null);
    }
}


