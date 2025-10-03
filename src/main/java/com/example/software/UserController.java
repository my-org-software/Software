package com.example.software;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.control.TableColumn;

    public class UserController {
    private User user;
    @FXML
    private Label labelName;
    @FXML
    private Button logOutAdmin;
        @FXML
        private TableView<Book> tableViewBooks;
        @FXML
        private TableColumn<Book,String> colAuother;

        @FXML
        private TableColumn<Book,String> colDueDate;

        @FXML
        private TableColumn<Book,String>colISB;

        @FXML
        private TableColumn<Book,String>colStatus;

        @FXML
        private TableColumn<Book,String>colTitile;

        private ObservableList<Book> bookList;


    public void initialize(){
        colTitile.setCellValueFactory(new PropertyValueFactory<>("title"));
        colISB.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colAuother.setCellValueFactory(new PropertyValueFactory<>("author"));
        bookList = FXCollections.observableArrayList();
        /*bookList.add(new Book("C++","mo","123"));
        bookList.add(new Book("Clean Code", "Robert Martin","11144"));
        bookList.add(new Book("Effective Java", "Joshua Bloch","13255"));
        tableViewBooks.setItems(bookList);*/
    }
    public void setBookList(ObservableList<Book> bookList){
        ObservableList<Book> safeCopy = FXCollections.observableArrayList(bookList);
        this.bookList = safeCopy;
        tableViewBooks.setItems(this.bookList);

    }

    @FXML
    public void logOut(MouseEvent event) throws IOException {
        setCurrentUser(null);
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
    public void setCurrentUser(User user) {
        this.user = user;
        if (user != null) {
            labelName.setText("Welcome, " +user.getFullName());
        }
    }
}
