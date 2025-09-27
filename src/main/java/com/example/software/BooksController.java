package com.example.software;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class BooksController {
    @FXML
    private Label label;

    @FXML
    public void initialize() {
        User user = SessionManager.getCurrentUser();
        if (user != null) {
            label.setText("Welcome, " + user.getUsername());
        } else {
            label.setText("Welcome, Guest");
        }
    }
}
