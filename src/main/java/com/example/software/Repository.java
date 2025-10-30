package com.example.software;
import java.util.ArrayList;
import java.util.List;

public class Repository {
    private static Repository instance; // 🔸 Singleton
    private List<User> users = new ArrayList<>();
    private List<Book> books = new ArrayList<>();

    private Repository() {
        // بيانات مبدئية (اختيارية)
        users.add(new User("Admin", "admin", "1234", Type.user));
        users.add(new User("Mohammad", "user1", "1111", Type.user));
    }

    public static Repository getInstance() {
        if (instance == null) {
            instance = new Repository();
        }
        return instance;
    }

    // ---------------- Users ----------------
    public void addUser(User user) { users.add(user); }
    public List<User> getUsers() { return users; }

    public User findUser(String username, String password) {
        for (User u : users) {
            /*if (u.getUsername().equalsIgnoreCase(username) &&
                    u.getPassword().equals(password)) {
                return u;
            }*/
        }
        return null;
    }
    // ---------------- Books ----------------
    public void addBook(Book book) { books.add(book); }
    public List<Book> getBooks() { return books; }
}
