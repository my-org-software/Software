package com.example.software;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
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
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

public class LoginApplication  {
    @FXML
    private Button login;

    @FXML
    private PasswordField passward;

    @FXML
    private Button signUp;

    @FXML
    private TextField userName;

    @FXML
    private Label errorLabel;

    private ArrayList<User> usersList = new ArrayList<>(10);
    private  ArrayList<Admin> admin = new ArrayList<Admin>(10);
    public ArrayList<Book> books = new ArrayList<Book>(100);
    private Admin findAdmin;
    private User firstUser;

    public ObservableList<Book> bookItem = FXCollections.observableArrayList();
    public void initialize(){
        Admin admin1 = new Admin("admin","admin","123");
        Admin mo = new Admin("Khatib","mo","123");
        Admin malek = new Admin("Malek Sos","malek","123");
        Admin yazeed = new Admin("YZ Omar","yazeed","123");
        admin.add(admin1);
        admin.add(mo);
        admin.add(malek);
        admin.add(yazeed);
        User user1=new User("Eid","eid","123");
        User user2=new User("User","user","123");
        usersList.add(user1);
        usersList.add(user2);


        Book book=new Book("C++","mo","123");
        Book book1=new Book("Java","mo","333");
        Book book2=new Book("PY","mo","222");
        Book book3=new Book("JS","mo","111");
        Book book4=new Book("GO","mo","1231");

        //bookItem.addAll(book1,book2,book3,book4,book);
        bookItem.add(book1);
        bookItem.add(book2);
        bookItem.add(book3);
        bookItem.add(book4);
        books.addAll(Arrays.asList(book4,book3,book2,book1,book));
    }
    @FXML
    private void onClickLogin(MouseEvent event) throws IOException {
        String username = userName.getText();
        String password = passward.getText();
        if(username.isEmpty()||password.isEmpty()) {
            errorLabel.setText("Please fill all the fields");
        }else if (Type.admin==checkAdmin()){
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("admin-page.fxml"));
                Parent root = loader.load();
                AdminController controller = loader.getController();
                controller.setCurrentAdmin(findAdmin);

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene scene = new Scene(root);
                String css=this.getClass().getResource("application.css").toExternalForm();
                String css1 = this.getClass().getResource("login.css").toExternalForm();
                String css2 = this.getClass().getResource("style.css").toExternalForm();
                scene.getStylesheets().addAll(css,css1,css2);
                stage.setResizable(false);
                stage.setScene(scene);
                stage.show();
            }catch (IOException e) {
                e.printStackTrace();
            }

        } else if (Type.user==checkUser()) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("user-page.fxml"));
            Parent root = loader.load();
            UserController controller = loader.getController();
            controller.setCurrentUser(firstUser);
            //controller.setBookList(bookItem);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            String css=this.getClass().getResource("application.css").toExternalForm();
            String css1 = this.getClass().getResource("login.css").toExternalForm();
            String css2 = this.getClass().getResource("style.css").toExternalForm();
            scene.getStylesheets().addAll(css,css1,css2);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        } else {
            errorLabel.setText("Username or password is incorrect");
        }
    }

    Type checkAdmin() {
        String username = userName.getText().trim();
        String password = passward.getText();

        for (Admin a : admin) {
            if (a.getUserName().equals(username) && a.getPassword().equals(password)) {
                findAdmin = a;
                return a.getType();
            }
        }
        return null;
    }
    Type checkUser() {
        String username = userName.getText().trim();
        String password = passward.getText();

        for (User u : usersList) {
            if (u.getUserName().equals(username) && u.getPassword().equals(password)) {
                firstUser = u;
                return u.getType();
            }
        }
        return null;
    }
}
