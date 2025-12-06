package com.example.software;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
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
import java.util.Optional;

import javafx.scene.control.*;

/**
 * Controller class for the user interface in the library system.
 * <p>
 * Handles interactions with the user, such as borrowing items, viewing loans and fines, and logging out.
 * Connects UI components with the {@link UserService} for business logic.
 * </p>
 */
public class UserController {

    /**
     * Service for user operations like borrowing items and checking loans.
     */
    private UserService userService = new UserService();

    /**
     * List of loans for the current user.
     */
    private ArrayList<Loan> loans = new ArrayList<>();

    /**
     * The currently logged-in user.
     */
    private User user;

    // ---------------- FXML UI Components --------I am going to make him an offer he cant refuse---Don Corleone--------
    @FXML
    private TableView<Loan> loanTable;
    @FXML
    private Label labelName;
    @FXML
    private TextField searchField;
    @FXML
    private Button logOutAdmin;
    @FXML
    private TableView<Item> tableViewItem;
    @FXML
    private TableView<Loan> tableLoans;
    @FXML
    private TableView<Loan> tableFines;
    @FXML
    private TableColumn<Item, String> colAuother;

    @FXML
    private TableColumn<Item, String> colDueDate;

    @FXML
    private TableColumn<Item, String> colISB;

    @FXML
    private TableColumn<Item, String> colStatus;

    @FXML
    private TableColumn<Item, String> colTitile;
    @FXML
    private TableColumn<Item, String> colArtist;

    @FXML
    private TableColumn<Item, String> colType;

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

    @FXML
    private TableColumn<Loan, String> typeLoan;
    @FXML
    private TableColumn<Loan, String> titleLoan;
    @FXML
    private TableColumn<Loan, String> dueDateLoan;
    @FXML
    private TableColumn<Loan, String> fine;


    /**
     * Initializes the controller after FXML loading.
     * <p>
     * Sets up table columns, handles double-click on items for borrowing, and connects with the {@link UserService}.
     * </p>
     */
    public void initialize() {
        setupLoanRowFactory();


        colTitile.setCellValueFactory(new PropertyValueFactory<>("title"));
        colISB.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colAuother.setCellValueFactory(cell -> {
            Item item = cell.getValue();
            if (item instanceof Book) {
                Book book = (Book) item;
                String a = book.getAuthor(); // أو اسم الـ getter الصحيح في Book
                return new SimpleStringProperty(a == null ? "" : a);
            }
            // for CDs or other Item types return empty
            return new SimpleStringProperty("");
        });

        colArtist.setCellValueFactory(cell -> {
            Item item = cell.getValue();
            if (item instanceof CD) {
                CD cd = (CD) item;
                String a = cd.getArtist(); // أو اسم الـ getter الصحيح في Book
                return new SimpleStringProperty(a == null ? "" : a);
            }
            // for CDs or other Item types return empty
            return new SimpleStringProperty("");
        });
        colType.setCellValueFactory(new PropertyValueFactory<>("category"));

        colIsbLoan.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        colTitleLoan.setCellValueFactory(new PropertyValueFactory<>("title"));
        colTypeLoan.setCellValueFactory(new PropertyValueFactory<>("category"));
        colDueDateLoan.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        colBorrowDateLoan.setCellValueFactory(new PropertyValueFactory<>("borrowDate"));
        ColRemiringLoan.setCellValueFactory(new PropertyValueFactory<>("remiringLoan"));

        typeLoan.setCellValueFactory(new PropertyValueFactory<>("type"));
        titleLoan.setCellValueFactory(new PropertyValueFactory<>("title"));
        dueDateLoan.setCellValueFactory(new PropertyValueFactory<>("dueDate"));
        fine.setCellValueFactory(new PropertyValueFactory<>("fine"));


        tableViewItem.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Item selectedItem = tableViewItem.getSelectionModel().getSelectedItem();
                if (selectedItem != null) {
                    boolean result = userService.borrowItem(user, selectedItem);
                    if (result) {
                        setLoans();
                        setTableLoans();
                        tableViewItem.refresh();
                        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                        alert.setTitle("Book Borrowed");
                        alert.setHeaderText(null);
                        alert.setContentText("You have borrowed \"" + selectedItem.getTitle() + "\" successfully!");
                        alert.showAndWait();
                    } else {
                        /*javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
                        alert.setTitle("Already Borrowed");
                        alert.setHeaderText(null);
                        alert.setContentText("This Item is already borrowed!");
                        alert.showAndWait();*/
                        javafx.scene.control.Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                        alert.setTitle("Item Already Borrowed");
                        alert.setHeaderText("This item is currently borrowed.");
                        alert.setContentText("Would you like us to notify you by email once it is returned by the other user?");
                        Optional<ButtonType> result1 = alert.showAndWait();
                        if (result1.isPresent() && result1.get() == ButtonType.OK) {
                            if(userService.searchLoan(selectedItem.getIsbn(),user)){
                                javafx.scene.control.Alert a = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                                a.setTitle("Book Already Borrowed");
                                a.setHeaderText(null);
                                a.setContentText("You Already Borrowed This Book: " + selectedItem.getTitle());
                                a.showAndWait();
                            }else {
                                javafx.scene.control.Alert a = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                                a.setTitle("Return Notification Scheduled");
                                a.setHeaderText(null);
                                a.setContentText("You will receive an email notification once this Item is returned and becomes available for borrowing.");
                                a.showAndWait();
                                userService.addUserToWaitingList(user, selectedItem);
                            }

                        }
                    }
                }
            }
            userService.printAllWaitingUsers(user);
        });

        tableLoans.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Loan selectedLoan = tableLoans.getSelectionModel().getSelectedItem();
                if (selectedLoan != null) {
                    tableViewItem.refresh();
                    boolean result = userService.payLoan(selectedLoan.getIsbn());
                    if (result) {
                        setLoans();
                        setTableLoans();
                        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                        alert.setTitle("Item returned");
                        alert.setHeaderText(null);
                        alert.setContentText("Item " + selectedLoan.getTitle() + " returned successfully.");
                        alert.showAndWait();
                        userService.checkItemInWaitingList(selectedLoan.getItem());
                    } else {
                        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Something went wrong");
                        alert.setHeaderText(null);
                        alert.setContentText("The item was not returned !");
                        alert.showAndWait();
                    }
                }
            }
        });

        tableFines.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                Loan selectedLoan = tableFines.getSelectionModel().getSelectedItem();
                if (selectedLoan != null) {
                    boolean result = userService.payFine(selectedLoan.getIsbn());
                    if (result) {
                        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                        alert.setTitle("Payment Successful");
                        alert.setHeaderText(null);
                        alert.setContentText("The fine for this item: '"+selectedLoan.getItem().getTitle() +"' has been paid successfully.");
                        alert.showAndWait();
                        setTableLoans();
                        setTableFines();
                        refreshAllTables();
                        userService.checkItemInWaitingList(selectedLoan.getItem());
                    }
                } else {
                    javafx.scene.control.Alert alert = new javafx.scene.control.Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Something went wrong");
                    alert.setHeaderText(null);
                    alert.setContentText("The item was not returned! Please try again.");
                    alert.showAndWait();
                }
            }
        });


        //Setting a listener for searchfield (searching in library table By ISBN Or Title Or Author Or Artist)
        ObservableList<Item> observableList =
                FXCollections.observableArrayList(userService.getLibraryItems());
        FilteredList<Item> filtered = new FilteredList<>(observableList, p -> true);
        searchField.textProperty().addListener((obs, oldV, newV) -> {
            filtered.setPredicate(item -> {
                if (newV == null || newV.isEmpty()) return true;
                String lower = newV.toLowerCase().trim();
                boolean matchTitle = item.getTitle() != null && item.getTitle().toLowerCase().contains(lower);
                boolean matchIsbn = item.getIsbn() != null && item.getIsbn().toLowerCase().contains(lower);
                boolean matchAuthor = false, matchArtist = false;
                if (item instanceof Book b) {
                    matchAuthor = b.getAuthor() != null && b.getAuthor().toLowerCase().contains(lower);
                } else {
                    matchArtist = ((CD) item).getArtist() != null && ((CD) item).getArtist().toLowerCase().contains(lower);
                }
                return matchTitle || matchIsbn || matchAuthor || matchArtist;
            });
        });
        SortedList<Item> sorted = new SortedList<>(filtered);
        sorted.comparatorProperty().bind(tableViewItem.comparatorProperty());
        tableViewItem.setItems(sorted);


    }


    /**
     * Populates the library table with all available items.
     */
    public void setLibraryTableView() {
        ObservableList<Item> observableBooks = FXCollections.observableArrayList(userService.getLibraryItems());
        tableViewItem.setItems(observableBooks);
    }

    /**
     * Logs out the current user and loads the login page.
     *
     * @param event the mouse event
     * @throws IOException if the login page cannot be loaded
     */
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

    /**
     * Sets the currently logged-in user.
     *
     * @param user the {@link User} to set as current
     */
    public void setCurrentUser(User user) {
        this.user = user;
        if (user != null) {
            labelName.setText("Welcome, " + user.getFullName());
        }
    }

    /**
     * Shows the items table and hides loans and fines tables.
     */
    @FXML
    public void setVisibaleTableViewItemPane(ActionEvent event) throws IOException {
        setLabelMsgsgFine();
        tableViewItem.setVisible(true);
        tableLoans.setVisible(false);
        tableFines.setVisible(false);
    }

    /**
     * Shows the loans table and hides items and fines tables.
     */
    @FXML
    public void setVisibaleTableViewLoanPane(ActionEvent event) throws IOException {
        tableViewItem.setVisible(false);
        tableLoans.setVisible(true);
        tableFines.setVisible(false);
        setTableLoans();
    }

    /**
     * Shows the fines table and hides items and loans tables.
     */
    @FXML
    public void setVisibaleTableViewFinesPane(ActionEvent event) throws IOException {
        setTableFines();
        tableViewItem.setVisible(false);
        tableLoans.setVisible(false);
        tableFines.setVisible(true);
    }

    /**
     * Updates the user's loans list from the service.
     */
    public void setLoans() {
        this.loans = userService.getUserLoans(this.user);
    }

    /**
     * Populates and refreshes the loans table.
     */
    public void setTableLoans() {
        setLoans();
        ObservableList<Loan> observableLoans = FXCollections.observableArrayList(loans);
        tableLoans.setItems(observableLoans);
        tableLoans.refresh();
    }

    /**
     * Populates and refreshes the fines table.
     * <p>
     * Checks for overdue loans and updates the fines accordingly.
     * </p>
     */
    public void setTableFines() {
        List<Loan> l1 = userService.overDueLoans(this.user);
        userService.updateUserStatus(this.user);
        userService.applyFine(this.user);
        ObservableList<Loan> observableLoans = FXCollections.observableArrayList(l1);
        tableFines.setItems(observableLoans);
        tableFines.refresh();
    }
    public void refreshAllTables() {
        tableLoans.refresh();
        tableFines.refresh();
        tableViewItem.refresh();

    }

    @FXML
    private Label labelMsgFine;

    @FXML
    public void setLabelMsgsgFine() {
        userService.checkAndUpdateOverdue(this.user);
        //List<Loan> l1 = userService.overDueLoans(this.user);
        if (this.user.getStatus()==UserStatus.BLOCKED) {
            tableViewItem.setDisable(true);
            labelMsgFine.setText("You currently have overdue items. Please return them before borrowing new ones.");

        } else {
            tableViewItem.setDisable(false);
            labelMsgFine.setText("");
        }

    }

    private void setupLoanRowFactory() {
        tableLoans.setRowFactory(tv -> new TableRow<Loan>() {
            @Override
            protected void updateItem(Loan loan, boolean empty) {
                super.updateItem(loan, empty);

                if (loan == null || empty) {
                    setDisable(false);
                    setStyle("");
                    return;
                }

                if (loan.getUser().getStatus()==UserStatus.BLOCKED) {
                    setDisable(true);
                    setStyle("-fx-opacity: 0.4; -fx-background-color: #e6e6e6;");
                } else {
                    setDisable(false);
                    setStyle("");
                }
            }
        });
    }


}
