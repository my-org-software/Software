package com.example.software;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login-page3.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1200, 650);
        String css=this.getClass().getResource("application.css").toExternalForm();
        scene.getStylesheets().add(css);
        stage.setTitle("Login Page");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
        User user = new User("Malek", "user", "123", Type.user);
        Admin admin = new Admin("Khatib","mo","123", Type.admin);

        Repository repo  = Repository.getInstance();
        repo.addPerson(user);
        repo.addPerson(admin);
    }
    public static void main(String[] args) {
        launch();//qwe
    }
}