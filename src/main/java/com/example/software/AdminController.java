package com.example.software;

import javafx.event.ActionEvent;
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

import java.io.IOException;
import java.util.ArrayList;

public class AdminController {
    @FXML
    private Label labelName;
    @FXML
    private Button logOutAdmin;

    private Admin admin;


    @FXML
    private TextField author;

    @FXML
    private Button submitAddBook;

    @FXML
    private ComboBox<String> compoBookCd;

    @FXML
    private TextField isb;

    @FXML
    private TextField titile;

    @FXML
    private Pane formAddBook;

    @FXML
    private Button btnAddBook;

    public static ArrayList<Book> bookList=new ArrayList<>(100);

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
}
