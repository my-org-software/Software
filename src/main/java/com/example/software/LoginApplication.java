package com.example.software;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Controller class for handling the login functionality of the library application.
 * <p>
 * Handles login for both admins and regular users, validates credentials,
 * and loads the appropriate user interface pages.
 * </p>
 */
public class LoginApplication {
    /**
     * Singleton repository instance for accessing library data.
     */
    private Repository repo = Repository.getInstance();
    /**
     * Password input field from the login UI.
     */
    @FXML
    private PasswordField passward;

    /**
     * Username input field from the login UI.
     */
    @FXML
    private TextField userName;

    /**
     * Label to display error messages on the login UI.
     */
    @FXML
    private Label errorLabel;


    /**
     * Handles login button click from the UI.
     * <p>
     * Validates user input, checks credentials against the repository,
     * and loads the appropriate page for admin or user.
     * </p>
     *
     * @param event the {@link MouseEvent} triggered by clicking the login button
     */
    @FXML
    void onClickLogin(MouseEvent event) {
        String username = userName.getText().trim();
        String password = passward.getText().trim();
        AuthService authService = new AuthService();
        Person p = authService.login(username, password);
        try {
            if (p == null) {
                errorLabel.setText("Username or password is incorrect");
                return;
            }
            FXMLLoader loader;
            Parent root;
            if (p.getType() == Type.admin) {
                loader = new FXMLLoader(getClass().getResource("admin-page.fxml"));
                root = loader.load();
                AdminController controller = loader.getController();
                controller.setCurrentAdmin((Admin) p);
                controller.SetTableViewBooks();
            } else if (p.getType() == Type.user) {
                loader = new FXMLLoader(getClass().getResource("user-page.fxml"));
                root = loader.load();
                UserController controller = loader.getController();
                controller.setCurrentUser((User) p);
                //controller.setLibraryTableView();
                controller.setLoans();//
                controller.setLabelMsgsgFine();
                //***** Mohammed Dont Delete This******* لازم تعدلها اول ما يشغل البرنامج
                //This For Sending Real Email
/*                EmailNotifier notifier = new EmailNotifier();
                repo.librarian.addObserver(notifier);
                repo.librarian.checkOverdue(repo.getLoans());*/
            } else {
                throw new IllegalStateException("Unknown user type: " + p.getType());
            }
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            String css1 = this.getClass().getResource("application.css").toExternalForm();
            String css2 = this.getClass().getResource("login.css").toExternalForm();
            String css3 = this.getClass().getResource("style.css").toExternalForm();
            scene.getStylesheets().addAll(css1, css2, css3);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Failed to load the page. Please try again.");
        }
    }

    @FXML
    public void onClickSignup(MouseEvent event) throws IOException {
        try {
            FXMLLoader loader;
            Parent root;
            loader = new FXMLLoader(getClass().getResource("register-page.fxml"));
            root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            String css1 = this.getClass().getResource("application.css").toExternalForm();
            String css2 = this.getClass().getResource("login.css").toExternalForm();
            String css3 = this.getClass().getResource("style.css").toExternalForm();
            scene.getStylesheets().addAll(css1, css2, css3);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Failed to load the page. Please try again.");
        }
    }
}
