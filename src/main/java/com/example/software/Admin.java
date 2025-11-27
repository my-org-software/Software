package com.example.software;

import javafx.beans.property.SimpleObjectProperty;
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
import javax.print.DocFlavor;
import java.net.URL;


import javax.print.DocFlavor;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ResourceBundle;

public class Admin extends Person {
    private Admin admin;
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
    private TableColumn<Item, String> status;
    @FXML
    private TableView<Item> tableViewBooks;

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
        //DueDateCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));

        DueDateCol.setCellValueFactory(cellData -> {
            Item item = cellData.getValue();
            if (Status.borrowed.equals(item.getStatus())) {
                return new SimpleObjectProperty<>(item.getDueDate());
            } else {
                return new SimpleObjectProperty<>(null);
            }
        });


    }

    public void setCurrentAdmin(Admin admin){
        this.admin = admin;
        if (admin != null) {
            labelName.setText("Welcome, " + admin.getFullName());

        }
    }

    public void  SetTableViewBooks(){
        ObservableList<Item> observableBooks = FXCollections.observableArrayList();
        observableBooks.addAll(bookList);
        tableViewBooks.getItems().clear();
        tableViewBooks.setItems(observableBooks);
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

    /**
     * Handles the event of adding a new book to the library collection.
     *
     * <p>This method is triggered by an FXML UI event (mouse click). It reads
     * the input fields (title, ISBN, author), validates the data, checks if the
     * ISBN already exists in the library, and if not, creates a new {@link Book}
     * object and adds it to the {@code bookList}.</p>
     *
     * <p>The UI labels and text fields are updated accordingly to give the user
     * feedback about the action result.</p>
     *
     * @param event the mouse event generated by clicking the "Add Book" button
     * @throws IOException if an FXML-related error occurs while updating UI components
     */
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

    @FXML
    public void displayItemBorrowed(MouseEvent event) throws IOException {
        ObservableList<Item> observableItem = FXCollections.observableArrayList();
        for(Item item:bookList){
            if(item.isBorrowed()){
                observableItem.add(item);
            }
        }
        tableViewBooks.getItems().clear();
        tableViewBooks.setItems(observableItem);
    }
}


