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

public class LoginApplication  {
    private Repository repo = Repository.getInstance();
    @FXML
    private PasswordField passward;
    @FXML
    private TextField userName;
    @FXML
    private Label errorLabel;


    private List<Person> PersonList = new ArrayList<Person>();
    public static List<Book> bookList = new  ArrayList<Book>();
    public List<Loan> loans=new ArrayList<>();
    public ObservableList<Loan> observableLoans= FXCollections.observableArrayList();
    private Admin LoggedAdmin = null;
    private User Loggeduser = null;
    @FXML
    void onClickLogin(MouseEvent event) {
        String username = userName.getText().trim();
        String password = passward.getText().trim();
        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please fill all the fields");
            return;
        }
        try {
            Person p = repo.checkPerson(username, password);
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
                controller.setLabelNumBookCd(repo.getBooks().size());// + CD Rememper thats
                controller.setLabelNumOfUser((int) repo.getUsers().size());
            } else if (p.getType() == Type.user) {
                loader = new FXMLLoader(getClass().getResource("user-page.fxml"));
                root = loader.load();
                UserController controller = loader.getController();
                controller.setCurrentUser((User) p);
                //controller.setBookList((ArrayList<Book>) repo.getBooks()); we don't need it replace it in userService class
                controller.setLibraryTableView();
                controller.setLoans();
                //repo.librarian.addObserver(new EmailNotifier());
                //repo.librarian.checkOverdue(repo.getLoans());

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
}
