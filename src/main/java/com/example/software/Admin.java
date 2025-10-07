package com.example.software;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javax.print.DocFlavor;
import java.net.URL;


import javax.print.DocFlavor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Admin extends Person {

    @FXML
    private Label labelName;
    @FXML
    private Button logOutAdmin;

    private Admin admin;

    @FXML
    private Label labelTotaleBook;


    @FXML
    private TextField author;

    @FXML
    private Button submitAddBook;

    @FXML
    private TextField isbn;

    @FXML
    private TextField title;

    @FXML
    private Pane formAddBook;

    @FXML
    private Button btnAddBook;
    @FXML
    private Button cdBtn;
    @FXML
    private Button bookBtn;

    @FXML
    private TextField artist;
    @FXML
    private Pane paneBook;
    @FXML
    private Pane paneCd;

    public static ArrayList<Book> bookList;

    public void setCurrentAdmin(Admin admin){
        this.admin = admin;
        if (admin != null) {
            labelName.setText("Welcome, " + admin.getFullName());
        }
    }

    public void logOut(MouseEvent event) throws IOException {
        setCurrentAdmin(null);
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("login-page3.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            String css = this.getClass().getResource("application.css").toExternalForm();
            String css1 = this.getClass().getResource("login.css").toExternalForm();
            String css2 = this.getClass().getResource("style.css").toExternalForm();
            scene.getStylesheets().addAll(css, css1, css2);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        }catch(IOException e){
            e.printStackTrace();
        }
    }
    @FXML
    public void displayFormAddItem(MouseEvent event) throws IOException {
        formAddBook.setVisible(true);
    }
    @FXML
    public void addBook(MouseEvent event) throws IOException {
        System.out.println(bookList.size());
        String title =this.title.getText();
        String isbn = this.isbn.getText();
        String author = this.author.getText();
        bookList.add(new Book(title,isbn,author));
        System.out.println(bookList.size());
    }

    @FXML
    public void bookBtnClick(MouseEvent event) throws IOException {
        paneBook.setVisible(true);
        paneCd.setVisible(false);
    }
    @FXML
    public void cdBtnClick(MouseEvent event) throws IOException {
        paneCd.setVisible(true);
        paneBook.setVisible(false);
    }
    public Admin(String fullName, String userName, String password, Type type) {
        super(fullName, userName, password, type);
    }
    public Admin() {
        super(null, null, null, null);
    }

    public void setBookList(ArrayList<Book> bookList) {
        Admin.bookList = bookList;
    }
}
