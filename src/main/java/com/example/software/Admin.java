package com.example.software;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javax.print.DocFlavor;
import java.net.URL;


import javax.print.DocFlavor;
import java.io.IOException;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Admin extends Person {
    private Admin admin;


    @FXML
    private TextField artist;

    @FXML
    private TextField author;

    @FXML
    private TextField author1;

    @FXML
    private Button bookBtn;

    @FXML
    private Button btnAddBook;

    @FXML
    private Button cdBtn;

    @FXML
    private Button editBook;

    @FXML
    private Button editBookbtn;

    @FXML
    private Pane formAddBook;

    @FXML
    private TextField isbn;

    @FXML
    private TextField isbn1;

    @FXML
    private Label labelName;

    @FXML
    private Label labelTotaleBook;

    @FXML
    private Button logOutAdmin;

    @FXML
    private Pane paneBook;

    @FXML
    private Pane paneCd;

    @FXML
    private Pane paneEditBook;

    @FXML
    private Pane paneFormEdiitBook;

    @FXML
    private Button searchBookBtn;

    @FXML
    private Button submitAddBook;

    @FXML
    private Button submitAddCd;

    @FXML
    private TextField titile1;

    @FXML
    private TextField titile2;

    @FXML
    private TextField title;

    @FXML
    private TextField title1;

    @FXML
    private ScrollPane totaleBookCd;
    @FXML
    private TextField searchTextField;
    @FXML
    private Label InfoTxt_Edit_Delete;
    @FXML
    private Label InfoTxt_Add;
    @FXML
    private Pane udePaneBook;

    @FXML
    private Pane udePaneCD;

    @FXML
    private Pane uedBtnsPane;

    @FXML
    private RadioButton itemRBBook;

    @FXML
    private RadioButton itemRBCd;

    @FXML
    private ToggleGroup itemGroup;
    public static ArrayList<Book> bookList;

    private Book LocatedBook = null;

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
        paneEditBook.setVisible(false);
        this.title.clear();
        this.isbn.clear();
        this.author.clear();
    }
    @FXML
    public void addBook(MouseEvent event) throws IOException {

            System.out.println(bookList.size());
            String title = this.title.getText();
            String isbn = this.isbn.getText();
            String author = this.author.getText();
            if (!BookInList(isbn)) { //Check If The Book Not Exist In The List If Not Add
                bookList.add(new Book(title, isbn, author));
                this.title.clear();
                this.isbn.clear();
                this.author.clear();
                InfoTxt_Add.setTextFill(Color.GREEN);
                InfoTxt_Add.setText("Book Added");
            }else {
                InfoTxt_Add.setTextFill(Color.RED);
                InfoTxt_Add.setText("Book ISBN already exists");
            }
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

    @FXML
    public void editBook(MouseEvent event) throws IOException {
        paneEditBook.setVisible(true);
        formAddBook.setVisible(false);
    }

/**problemssssssssssssssssssssssss*/
    @FXML
    private void onItemBookSelected(ActionEvent event) throws IOException {
        try {
            udePaneBook.setVisible(true);
            udePaneCD.setVisible(false);
            uedBtnsPane.setVisible(true);

            boolean found = false;
            String searchIsbn = searchTextField.getText(); // TextField مخصص للبحث

            for (Book b : bookList) {
                if (b.getIsbn().equals(searchIsbn)) {
                    title.setText(b.getTitle());
                    isbn.setText(b.getIsbn());
                    author.setText(b.getAuthor());
                    System.out.println("Book found: " + b.getTitle());
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Book not found");
                InfoTxt_Add.setText("Book Not Found");
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error: " + e.getMessage());
        }
    }


    @FXML
    private void onItemCDSelected() {
        udePaneCD.setVisible(true);
        udePaneBook.setVisible(false);
        uedBtnsPane.setVisible(true);
    }



    @FXML
    public void Search_EditI_DeleteItembtnClick(MouseEvent event) throws IOException {
        paneFormEdiitBook.setVisible(true);
        LocatedBook = null;
        String isbn = searchTextField.getText();
        for(Book book:bookList){
            if(book.getIsbn().equals(isbn)){
                LocatedBook = book;
            }
        }

        if (LocatedBook != null){
            title1.setText(LocatedBook.getTitle());
            author1.setText(LocatedBook.getAuthor());
            isbn1.setText(LocatedBook.getIsbn());
        }else {
            //Not Found
            InfoTxt_Edit_Delete.setTextFill(Color.RED);
            InfoTxt_Edit_Delete.setText("No book found");
        }

    }

    @FXML
    public void deleteItemBtnClick(MouseEvent event) throws IOException {
        try {
            if(udePaneBook.isVisible()){

            } else if (udePaneCD.isVisible()) {
            }
        }catch (Exception e){
            System.out.println(e);
        }

    }

    /*public void deleteBook(){

    }*/

    @FXML
    public void SubmitEditBook(MouseEvent event) throws IOException {
        if(title1.getText().isEmpty() && author1.getText().isEmpty() && isbn1.getText().isEmpty()){
            //Fill
        }else {
            //Edited
            LocatedBook.setTitle(title1.getText());
            LocatedBook.setAuthor(author1.getText());
            LocatedBook.setIsbn(isbn1.getText());
            InfoTxt_Edit_Delete.setTextFill(Color.GREEN);
            InfoTxt_Edit_Delete.setText("Edited");
            title1.clear();
            author1.clear();
            isbn1.clear();
        }
    }
    /*
    void deleteBook(MouseEvent event) throws IOException {
        bookList.remove(LocatedBook);
        title1.setText("");
        author1.setText("");
        isbn1.setText("");
        searchTextField.setText("");
    }
    */

    boolean BookInList(String isbn){
        for(Book book:bookList){

            if(book.getIsbn().equals(isbn)){
                return true;//Book Exists
            }
        }
        return false;//Book Does Not Exist
    }

}
