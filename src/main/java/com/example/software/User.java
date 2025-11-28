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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class User extends Person {
    public User(String fullName, String userName, String password, Type type) {
        super(fullName, userName, password, Type.user);
    }
    //private ObservableList<Loan> observableLoans = FXCollections.observableArrayList();
    private List<Book> bookList;
    private ArrayList<Loan> loans = new ArrayList<>();
    private User user;
    private Repository repo =   Repository.getInstance();

    @FXML
    private TableView<Loan> loanTable;
    @FXML
    private Label labelName;
    @FXML
    private Button logOutAdmin;
    @FXML
    private TableView<Item> tableViewItem;
    @FXML
    private TableView<Loan> tableLoans;
    @FXML
    private TableView<Item> tableFines;
    @FXML
    private TableColumn<Book, String> colAuother;

    @FXML
    private TableColumn<Book, String> colDueDate;

    @FXML
    private TableColumn<Book, String> colISB;

    @FXML
    private TableColumn<Book, String> colStatus;

    @FXML
    private TableColumn<Book, String> colTitile;

    @FXML
    private TableColumn<Book, String> colType;

    @FXML
    private TableColumn<Item, String> ColRemiringLoan;

    @FXML
    private TableColumn<Item, String> colBorrowDateLoan;

    @FXML
    private TableColumn<Item, String> colDueDateLoan;

    @FXML
    private TableColumn<Item, String> colTypeLoan;
    @FXML
    private TableColumn<Item, String> colTitleLoan;

    @FXML
    private TableColumn<Item, String> colIsbLoan;

    public void initialize() {

        colTitile.setCellValueFactory(new PropertyValueFactory<>("title"));
        colISB.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colAuother.setCellValueFactory(new PropertyValueFactory<>("author"));
        colType.setCellValueFactory(new PropertyValueFactory<>("category"));
        /*colIsbLoan.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colStatusLoan.setCellValueFactory(new PropertyValueFactory<>("status"));
        colTitleLoan.setCellValueFactory(new PropertyValueFactory<>("title"));
        colAuthorLoan.setCellValueFactory(new PropertyValueFactory<>("author"));
        colTypeLoan.setCellValueFactory(new PropertyValueFactory<>("category"));
        colDueDateLoan.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colBorrowDateLoan.setCellValueFactory(new PropertyValueFactory<>("borrowDate"));
        ColRemiringLoan.setCellValueFactory(new PropertyValueFactory<>("remiringLoan"));*/
        tableViewItem.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Item selectedItem = tableViewItem.getSelectionModel().getSelectedItem();

                if (selectedItem != null) {
                    if (selectedItem.getStatus() == Status.Not_borrowed) {
                        selectedItem.borrow();
                        Loan newLoan = new Loan(user, selectedItem);
                        repo.addLoan(newLoan);
                        setLoans();
                        tableViewItem.refresh();
                        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                        alert.setTitle("Book Borrowed");
                        alert.setHeaderText(null);
                        alert.setContentText("You have borrowed \"" + selectedItem.getTitle() + "\" successfully!");
                        alert.showAndWait();

                    } else {
                        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                        alert.setTitle("Already Borrowed");
                        alert.setHeaderText(null);
                        alert.setContentText("This book is already borrowed!");
                        alert.showAndWait();
                    }
                }
            }
        });
    }

    public void setBookList(List<Book> bookList) {
        this.bookList = bookList;
    }

    public void setLibraryTableView() {
        ObservableList<Item> observableBooks = FXCollections.observableArrayList(bookList);
        tableViewItem.setItems(observableBooks);
    }

    public User() {

        super(null, null, null, Type.user);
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setCurrentUser(User user) {
        this.user = user;
        if (user != null) {
            labelName.setText("Welcome, " + user.getFullName());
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
        setTableLoans();
        System.out.println(loans.size());
        colIsbLoan.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colTitleLoan.setCellValueFactory(new PropertyValueFactory<>("title"));
        colTypeLoan.setCellValueFactory(new PropertyValueFactory<>("category"));
        colDueDateLoan.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colBorrowDateLoan.setCellValueFactory(new PropertyValueFactory<>("borrowDate"));
        ColRemiringLoan.setCellValueFactory(new PropertyValueFactory<>("remiringLoan"));
    }

    @FXML
    public void setVisibaleTableViewFinesPane(ActionEvent event) throws IOException {
        tableViewItem.setVisible(false);
        tableLoans.setVisible(false);
        tableFines.setVisible(true);
    }

    public void setLoans() {
        ArrayList<Loan> _loans = new ArrayList<>();
        for (Loan loan : repo.getLoans()) {
            if(loan.getUser().getUserName().equals(user.getUserName())) {
                _loans.add(loan);

            }
        }
        loans = _loans;
    }

    public void setTableLoans() {

        ObservableList<Loan> observableLoans = FXCollections.observableArrayList(loans);
        tableLoans.setItems(observableLoans);
        tableLoans.refresh();
        for (Loan loan : observableLoans) {
            System.out.println(loan);
        }

    }

}
