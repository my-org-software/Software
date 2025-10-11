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
    private TextField eduArtistCd;

    @FXML
    private TextField eduAuthorBook;

    @FXML
    private TextField eduAuthorCD;

    @FXML
    private TextField eduIsbnBook;

    @FXML
    private TextField eduIsbnCD;

    @FXML
    private TextField eduTitleBook;

    @FXML
    private TextField eduTitleCD;

    @FXML
    private Label emptyIsbn;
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
                Book b = new Book(title, author,isbn);
                bookList.add(b);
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
        Book b=new Book("c++","krestal","1");
        Book b1=new Book("js","jo","2");
        Book b2=new Book("py","frix","3");
        Book b3=new Book("kotlin","abd","4");
        bookList.add(b);
        bookList.add(b1);
        bookList.add(b2);
        bookList.add(b3);
        for(Book bo : bookList){
            System.out.println(bo);
        }
    }


    @FXML
    private void onItemBookSelected(ActionEvent event) throws IOException {
        try {
            hidePane();
            if (searchTextField.getText().equals("")) {
                emptyIsbn.setText("Please Enter Book ID");
                udePaneCD.setVisible(false);
                udePaneBook.setVisible(false);
                uedBtnsPane.setVisible(false);
            }else{
                if (searchBook(searchTextField.getText())!=null) {
                    emptyIsbn.setText("Book Information ");
                    udePaneBook.setVisible(true);
                    udePaneCD.setVisible(false);
                    uedBtnsPane.setVisible(true);
                    eduTitleBook.setText(searchBook(searchTextField.getText()).getTitle());
                    eduAuthorBook.setText(searchBook(searchTextField.getText()).getAuthor());
                    eduIsbnBook.setText(searchBook(searchTextField.getText()).getIsbn());

                }else{
                    emptyIsbn.setText("This book is not available");
                }
            }
        }catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error: \n****\n" + e.getMessage());
        }
    }


    @FXML
    private void onItemCDSelected(ActionEvent event) throws IOException {
        try {
            hidePane();
            if (searchTextField.getText().equals("")) {
                emptyIsbn.setText("Please Enter CD ID");
                udePaneCD.setVisible(false);
                udePaneBook.setVisible(false);
                uedBtnsPane.setVisible(false);
            }else {
                emptyIsbn.setText("");
                udePaneCD.setVisible(true);
                udePaneBook.setVisible(false);
                uedBtnsPane.setVisible(true);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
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
            InfoTxt_Edit_Delete.setTextFill(Color.RED);
            InfoTxt_Edit_Delete.setText("No book found");
        }

    }

    @FXML
    public void deleteBookBtnClick(MouseEvent event) throws IOException {
        try {
            Book b=searchBook(searchTextField.getText());
            if(b!=null){
                bookList.remove(b);
                System.out.println("Remove Books :"+b.getTitle()+"\n*************************\n");
                for(Book b1 : bookList){
                    System.out.println(b1);
                }
            }
            else
                System.out.println(" \n************************\nBooks Not Founde \n*************************\n");

        }catch (Exception e){
            e.printStackTrace();
        }
    }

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

    boolean BookInList(String isbn){
        for(Book book:bookList){
            if(book.getIsbn().equals(isbn)){
                return true;//Book Exists
            }
        }
        return false;//Book Does Not Exist
    }

    Book searchBook(String isbn){
        for(Book book:bookList){
            if(book.getIsbn().equals(isbn)){
                return book;
            }
        }
        return null;
    }

    private void hidePane() {
        udePaneCD.setVisible(false);
        uedBtnsPane.setVisible(false);
        udePaneBook.setVisible(false);
    }

}


