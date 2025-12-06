package com.example.software;

public class AuthService {
    private final Repository repo = Repository.getInstance();


    public Person login(String username, String password) {
        if (username == null || password == null) return null;
        return repo.checkPerson(username.trim(), password.trim());
    }


    public boolean register(String fullName, String username, String password, String email) {
        if (fullName == null || username == null || password == null) return false;

        if (username.trim().isEmpty() || password.length() < 4) return false;


        boolean exists = repo.getPersons().stream()
                .anyMatch(p -> username.trim().equalsIgnoreCase(p.getUserName()));
        if (exists) return false;

        User user = new User(fullName, username.trim(), password.trim(), email, Type.user);
        repo.addPerson(user);
        return true;
    }
}
