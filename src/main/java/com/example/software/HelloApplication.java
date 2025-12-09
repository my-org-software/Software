package com.example.software;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.time.LocalDate;


public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        UserService userService = new UserService(AppContext.repo);
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login-page3.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1200, 650);
        String css = this.getClass().getResource("application.css").toExternalForm();
        scene.getStylesheets().add(css);
        stage.setTitle("Login Page");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
        User user = new User("Malek", "user", "123", "s12323343@stu.najah.edu",Type.user);
        //user.setEmail("s12323343@stu.najah.edu");
        User user1 = new User("khatib", "kh", "123","s12241358@stu.najah.edu" ,Type.user);
        Admin admin = new Admin("Khatib", "mo", "123","mo@gmail.com" ,Type.admin);
        Book b = new Book("cpp", "mo", "1");
        Book b1 = new Book("java", "mo", "2");
        Book b2 = new Book("js", "m", "3");
        Loan l = new Loan(user, b);
        Loan l1 = new Loan(user, b1);
        Loan l2 = new Loan(user, b2);
        l.getItem().setDueDate(LocalDate.now().minusDays(3));
        l1.getItem().setDueDate(LocalDate.now().minusDays(3));
        AppContext.repo.addPerson(user);
        AppContext.repo.addPerson(admin);
        AppContext.repo.addPerson(user1);
        AppContext.repo.addBook(b);
        AppContext.repo.addBook(b1);
        AppContext.repo.addBook(b2);
        AppContext.repo.addLoan(l);
        AppContext.repo.addLoan(l1);
        AppContext.repo.addLoan(l2);
        userService.checkAndUpdateOverdue(user);
        userService.checkAndUpdateOverdue(user1);
    }

    public static void main(String[] args) {
        launch();
    }
}