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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import javax.print.DocFlavor;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

public class User extends Person {
    public User(String fullName, String userName, String password, Type type) {
        super(fullName,userName,password,Type.user);
    }

    private User user;
    @FXML
    private Label labelName;
    @FXML
    private Button logOutAdmin;
    @FXML
    private TableView<Item> tableViewItem;
    @FXML
    private TableView<Item>tableLoans;
    @FXML
    private TableView<Item>tableFines;
    //Library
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


    //Loans
    @FXML
    private TableColumn<Item,String> LoanTypeCol;
    @FXML
    private TableColumn<Item,String> LoanIsbCol;
    @FXML
    private TableColumn<Item,String> LoanTitleCol;
    @FXML
    private TableColumn<Item,String> LoanAuthorCol;
    @FXML
    private TableColumn<Item,Status> LoanStatusCol;
    @FXML
    private TableColumn<Item,String> LoanArtistCol;
    @FXML
    private TableColumn<Item, LocalDate> LoanDueDateCol;
    @FXML
    private TableColumn<Item, LocalDate> LoanReturnCol;
    @FXML
    private TableColumn<Item, LocalDate> LoanRemainingCol;




    private ArrayList<Item> myItems;



    public void initialize(){
        colTitile.setCellValueFactory(new PropertyValueFactory<>("title"));
        colISB.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colAuother.setCellValueFactory(cellData -> { //here we specify that if the item is a book then get the author
            Item item = cellData.getValue();
            if (item instanceof Book book) {
                return new SimpleStringProperty(book.getAuthor());
            }                                                                                       //we do this because java gives an error when the item
            //is a CD (that dont has author) and we try to get it
            return new SimpleStringProperty("");
        });
        /*
        LoanTypeCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        LoanIsbCol.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        LoanTitleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        LoanAuthorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
        LoanStatusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        LoanArtistCol.setCellValueFactory(new PropertyValueFactory<>("artist"));
        LoanDueDateCol.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
       // LoanReturnCol.setCellValueFactory(new PropertyValueFactory<>("returnDate"));
        //LoanRemainingCol.setCellValueFactory(new PropertyValueFactory<>("remaining"));
*/
    }
    public void setBookList(List<Book> bookList) {
        ObservableList<Item> observableBooks = FXCollections.observableArrayList(bookList);
        tableViewItem.setItems(observableBooks);
    }

    public void Borrow(){
        Item item = tableViewItem.getSelectionModel().getSelectedItem();
        if (item != null) {
            if (!item.isBorrowed()) {
                myItems.add(item);
                item.borrow();
            } else {
                System.out.println("item is already borrowed");
            }
        }
    }

    public User(){

        super(null,null,null,Type.user);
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
    @FXML
    public void setVisibaleTableViewItemPane(ActionEvent event) throws IOException {
        tableViewItem.setVisible(true);
        tableLoans.setVisible(false);
        tableFines.setVisible(false);
    }

    @FXML
    public void setVisibaleTableViewLoanPane(ActionEvent event) throws IOException {
        tableViewItem.setVisible(false);
        tableLoans.setVisible(true);
        tableFines.setVisible(false);
    }

    @FXML
    public void setVisibaleTableViewFinesPane(ActionEvent event) throws IOException {
        tableViewItem.setVisible(false);
        tableLoans.setVisible(false);
        tableFines.setVisible(true);
    }



}
