package com.example.software;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

public class Admin extends Person {
    private Admin admin;

    private  ArrayList<Person> personList;
    @FXML
    private Pane dashboardPane;
    @FXML
    private Pane formAddItem;
    @FXML
    private Label numOfUserLabel;
    @FXML
    private Label labelTotaleBook;

    @FXML
    private Label labelTotaleCD;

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
    private Button editItem;

    @FXML
    private Button editBookbtn;

    @FXML
    private TextField isbn;

    @FXML
    private TextField isbn1;

    @FXML
    private Label labelName;


    @FXML
    private Button logOutAdmin;

    @FXML
    private Pane paneBook;

    @FXML
    private Pane paneCd;

    @FXML
    private Pane editItemPane;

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

    @FXML
    private TableColumn<Item, Category> TypeCol;
    @FXML
    private TableColumn<Item, String> ISBCol;
    @FXML
    private TableColumn<Item, String> TitleCol;
    @FXML
    private TableColumn<Item, String> AuthorCol;
    @FXML
    private TableColumn<Item, Status> StatusCol;
    @FXML
    private TableColumn<Item, String> ArtistCol;
    @FXML
    private TableColumn<Item, LocalDate> DueDateCol;
    @FXML
    private TableColumn<Item, String> BorrowingCol;

    @FXML
    private TableView<Item> tableViewBooks;

    @FXML
    private TableView<User> tableViewUsers;
    @FXML
    public static ArrayList<Book> bookList;

    private Book LocatedBook = null;

    public  void  initialize(){  //set columns of the table view in amin page --> dashboard
        TypeCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        ISBCol.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        TitleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        AuthorCol.setCellValueFactory(cellData -> { //here we specify that if the item is a book then get the author
            Item item = cellData.getValue();
            if (item instanceof Book book) {
                return new SimpleStringProperty(book.getAuthor());
            }                                                                                       //we do this because java gives an error when the item
                                                                                                    //is a CD (that dont has author) and we try to get it
            return new SimpleStringProperty("");
        });
        StatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        ArtistCol.setCellValueFactory(cellData -> {//here we specify that if the item is a CD then get the Artist
            Item item = cellData.getValue();
            if (item instanceof CD cd) {
                return new SimpleStringProperty(cd.getArtist());
            }
            return new SimpleStringProperty("");
        });
        DueDateCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
    }

    public void setCurrentAdmin(Admin admin){
        this.admin = admin;
        if (admin != null) {
            labelName.setText("Welcome, " + admin.getFullName());

        }
    }

    public void SetPersonList(ArrayList<Person> personList){
        this.personList = personList;
    }

    public void  SetTableViewBooks(){
        ObservableList<Item> observableBooks = FXCollections.observableArrayList();
        observableBooks.addAll(bookList);
        tableViewBooks.setItems(observableBooks);
    }

    public void  SetTableViewUsers(){
        ObservableList<User> usersOnly = personList.stream()
                .filter(p -> p instanceof User) //To filter the list we just want the users
                .map(p -> (User) p)
                .collect(Collectors.toCollection(FXCollections::observableArrayList));

        tableViewUsers.setItems(usersOnly);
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
        formAddItem.setVisible(true);
        editItemPane.setVisible(false);
        dashboardPane.setVisible(false);
        InfoTxt_Add.setText("");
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
            if(title.isEmpty() || isbn.isEmpty() || author.isEmpty()){
                InfoTxt_Add.setTextFill(Color.RED);
                InfoTxt_Add.setText("You did not fill in the data correctly");
            }
            else if (!BookInList(isbn)) {
                Book b = new Book(title, author,isbn);
                bookList.add(b);
                this.title.clear();
                this.isbn.clear();
                this.author.clear();
                setLabelNumBookCd(bookList.size());
                InfoTxt_Add.setTextFill(Color.GREEN);
                InfoTxt_Add.setText("Book Added");
            }else if(BookInList(isbn)) {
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

    /*
    @FXML
    public void editItem(MouseEvent event) throws IOException {
        editItemPane.setVisible(true);
        formAddItem.setVisible(false);
        dashboardPane.setVisible(false);
        emptyIsbn.setText("");
        udePaneBook.setVisible(false);
        uedBtnsPane.setVisible(false);
        udePaneCD.setVisible(false);
        searchTextField.clear();
        for(Book bo : bookList){
            System.out.println(bo);
        }
    }
    */

    @FXML
    private void onItemBookSelected(ActionEvent event) throws IOException {
        try {
            hidePane();
            if (searchTextField.getText().equals("")) {
                emptyIsbn.setText("Please Enter Book ID");
                udePaneCD.setVisible(false);
                udePaneBook.setVisible(false);
                uedBtnsPane.setVisible(false);
                emptyIsbn.setTextFill(Color.RED);

            }else{

                LocatedBook = searchBook(searchTextField.getText());
                if (LocatedBook !=null) {
                    emptyIsbn.setText("Book Information ");
                    emptyIsbn.setTextFill(Color.GREEN);
                    udePaneBook.setVisible(true);
                    udePaneCD.setVisible(false);
                    uedBtnsPane.setVisible(true);
                    eduTitleBook.setText(LocatedBook.getTitle());
                    eduAuthorBook.setText(LocatedBook.getAuthor());
                    eduIsbnBook.setText(LocatedBook.getIsbn());

                }else{
                    emptyIsbn.setText("This book is not available");
                    emptyIsbn.setTextFill(Color.RED);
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
    public  void DeleteUser(MouseEvent event) throws IOException {

        Person SelectedUser = tableViewUsers.getSelectionModel().getSelectedItem();
        if(SelectedUser!=null){

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText("Are you sure?");
            alert.setContentText("Do you really want to delete this user?");

// Show the dialog and wait for user response
            Optional<ButtonType> result = alert.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.OK) {
                System.out.println("User confirmed!");
                personList.remove(SelectedUser);
            } else {
                System.out.println("User canceled!");
            }

        }

    }



    @FXML
    public void deleteBookBtnClick(MouseEvent event) throws IOException {
        try {
            if(LocatedBook!=null){
                bookList.remove(LocatedBook);
                System.out.println("\n-------Remove Books\n*************************\n");
                emptyIsbn.setText("Book Deleted");
                emptyIsbn.setTextFill(Color.ORANGE);
            }
            else  //This is optional Not Necessary Because Whe already checked that when we clicked BookBtn (Search)
                System.out.println(" \n************************\nBooks Not Found \n*************************\n");
                emptyIsbn.setText("Book Not Found");
                emptyIsbn.setTextFill(Color.RED);
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    public void updateBookBtnClick(MouseEvent event) throws IOException {
        try {

            String newTitle = eduTitleBook.getText();
            String newAuthor = eduAuthorBook.getText();
            String newIsbn = eduIsbnBook.getText();
            if(LocatedBook!=null) {
                //if Located book that I have searched when I have clicked BookBtn != Null ----> Update
                emptyIsbn.setText("Book Updated");
                emptyIsbn.setTextFill(Color.GREEN);
                LocatedBook.setAuthor(newAuthor);
                LocatedBook.setTitle(newTitle);
                LocatedBook.setIsbn(newIsbn);
                eduTitleBook.setText("");
                eduAuthorBook.setText("");
                eduIsbnBook.setText("");
                searchTextField.setText("");
            }else  {

                emptyIsbn.setText("Book Not Found"); //This is optional Not Necessary Because Whe already checked that when we clicked BookBtn (Search)
                emptyIsbn.setTextFill(Color.RED);
                System.out.println("Book Not Found");
            }
        } catch (Exception e) {
            e.printStackTrace();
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

    public boolean updateBook(String oldIsbn, String newTitle, String newAuthor, String newIsbn) {
        for (Book book : bookList) {
            if (book.getIsbn().equals(oldIsbn)) {
                book.setTitle(newTitle);
                book.setAuthor(newAuthor);
                book.setIsbn(newIsbn);
                return true;
            }
        }
        return false;
    }
    @FXML
    public void setLabelNumBookCd(int size){
        labelTotaleBook.setText(size+"");
    }

    @FXML
    public void setLabelNumOfUser(int size){
        numOfUserLabel.setText(size+"");
    }


    @FXML
    public void setDashboardPane(MouseEvent event) throws IOException {
        dashboardPane.setVisible(true);
        SetTableViewBooks();
        formAddItem.setVisible(false);
        editItemPane.setVisible(false);
    }
}


