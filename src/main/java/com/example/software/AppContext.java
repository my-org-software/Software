package com.example.software;

public class AppContext {
    public static Repository repo = new Repository();
    public static UserService userService = new UserService(repo);
    public static AdminService adminService = new AdminService(repo);
}
