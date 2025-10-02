package com.example.software;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import java.io.IOException;

public class UserController {
    private User user;

    @FXML
    private ComboBox<String> comboBox;

    // استدعاء هذه الميثود عند الدخول للصفحة
    public void setCurrentUser(User user) {
        this.user = user;

        // إعداد القائمة
        comboBox.getItems().clear();
        comboBox.setPromptText("Welcome, " + user.getUsername());
        comboBox.getItems().addAll("LogOut");
        comboBox.setOnAction(event -> {
            String selected = comboBox.getValue();
            if ("LogOut".equals(selected)) {
                try {
                    // تحميل صفحة تسجيل الدخول
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("login-page3.fxml"));
                    Parent root = loader.load();

                    Stage stage = (Stage) comboBox.getScene().getWindow();
                    Scene scene = new Scene(root);
                    stage.setScene(scene);
                    stage.show();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
