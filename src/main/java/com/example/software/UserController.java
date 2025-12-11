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
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
    private UserService userService = new UserService(AppContext.repo);

    /**
     * List of loans for the current user.
     */
    private List<Loan> loans = new ArrayList<>();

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
    private TableColumn<Item, String> colRemiringLoan;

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

    @FXML
    private Label labelMsgFine;

    private static final String TITLE = "title";
    private static final String DUE_DATE = "dueDate";
    private static final String ISBN = "isbn";

    /**
     * Initializes the controller after FXML loading.
     * <p>
     * Sets up table columns, handlers, filtering and row factories.
     * </p>
     */
    public void initialize() {
        setUpItemColumns();
        setUpLoansTableColumns();
        setUpFinesTableColumns();

        configureItemTableActions();
        configureLoanTableActions();
        configureFineTableActions();

        setUpSearchFilter();
        setupLoanRowFactory();
    }

    // ------------------------------------------------------------------------
    //  Setup: Columns
    // ------------------------------------------------------------------------

    private void setUpItemColumns() {
        colTitile.setCellValueFactory(new PropertyValueFactory<>(TITLE));
        colISB.setCellValueFactory(new PropertyValueFactory<>(ISBN));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colDueDate.setCellValueFactory(new PropertyValueFactory<>(DUE_DATE));

        colAuother.setCellValueFactory(cell -> {
            Item item = cell.getValue();
            if (item instanceof Book book) {
                String a = book.getAuthor();
                return new SimpleStringProperty(a == null ? "" : a);
            }
            return new SimpleStringProperty("");
        });

        colArtist.setCellValueFactory(cell -> {
            Item item = cell.getValue();
            if (item instanceof CD cd) {
                String a = cd.getArtist();
                return new SimpleStringProperty(a == null ? "" : a);
            }
            return new SimpleStringProperty("");
        });

        colType.setCellValueFactory(new PropertyValueFactory<>("category"));
    }

    private void setUpLoansTableColumns() {
        colIsbLoan.setCellValueFactory(new PropertyValueFactory<>(ISBN));
        colTitleLoan.setCellValueFactory(new PropertyValueFactory<>(TITLE));
        colTypeLoan.setCellValueFactory(new PropertyValueFactory<>("category"));
        colDueDateLoan.setCellValueFactory(new PropertyValueFactory<>(DUE_DATE));
        colBorrowDateLoan.setCellValueFactory(new PropertyValueFactory<>("borrowDate"));
        colRemiringLoan.setCellValueFactory(new PropertyValueFactory<>("remiringLoan"));
    }

    private void setUpFinesTableColumns() {
        typeLoan.setCellValueFactory(new PropertyValueFactory<>("type"));
        titleLoan.setCellValueFactory(new PropertyValueFactory<>(TITLE));
        dueDateLoan.setCellValueFactory(new PropertyValueFactory<>(DUE_DATE));
        fine.setCellValueFactory(new PropertyValueFactory<>("fine"));
    }

    // ------------------------------------------------------------------------
    //  Setup: Table Actions
    // ------------------------------------------------------------------------

    private void configureItemTableActions() {
        tableViewItem.setOnMouseClicked(event -> {
            if (event.getClickCount() != 2) {
                return;
            }
            Item selectedItem = tableViewItem.getSelectionModel().getSelectedItem();
            handleItemDoubleClick(selectedItem);
        });
    }

    private void configureLoanTableActions() {
        tableLoans.setOnMouseClicked(event -> {
            if (event.getClickCount() != 2) {
                return;
            }
            Loan selectedLoan = tableLoans.getSelectionModel().getSelectedItem();
            handleLoanDoubleClick(selectedLoan);
        });
    }

    private void configureFineTableActions() {
        tableFines.setOnMouseClicked(event -> {
            if (event.getClickCount() != 2) {
                return;
            }
            Loan selectedLoan = tableFines.getSelectionModel().getSelectedItem();
            handleFineDoubleClick(selectedLoan);
        });
    }

    // ------------------------------------------------------------------------
    //  Handlers: Item table
    // ------------------------------------------------------------------------

    private void handleItemDoubleClick(Item selectedItem) {
        if (selectedItem == null) {
            return;
        }

        boolean result = userService.borrowItem(user, selectedItem);
        if (result) {
            handleSuccessfulBorrow(selectedItem);
        } else {
            handleBorrowConflict(selectedItem);
        }
    }

    private void handleSuccessfulBorrow(Item selectedItem) {
        setLoans();
        setTableLoans();
        tableViewItem.refresh();

        showInfoAlert(
                "Book Borrowed",
                "You have borrowed \"" + selectedItem.getTitle() + "\" successfully!"
        );
    }

    private void handleBorrowConflict(Item selectedItem) {
        Alert alert = showConfirmationAlert(
                "Item Already Borrowed",
                "This item is currently borrowed.",
                "Would you like us to notify you by email once it is returned by the other user?"
        );

        Optional<ButtonType> result1 = alert.showAndWait();
        if (result1.isPresent() && result1.get() == ButtonType.OK) {
            processWaitingListForItem(selectedItem);
        }
    }

    private void processWaitingListForItem(Item selectedItem) {
        if (userService.searchLoan(selectedItem.getIsbn(), user)) {
            showInfoAlert(
                    "Book Already Borrowed",
                    "You Already Borrowed This Book: " + selectedItem.getTitle()
            );
        } else {
            showInfoAlert(
                    "Return Notification Scheduled",
                    "You will receive an email notification once this Item is returned and becomes available for borrowing."
            );
            userService.addUserToWaitingList(user, selectedItem);
        }
    }

    // ------------------------------------------------------------------------
    //  Handlers: Loans table
    // ------------------------------------------------------------------------

    private void handleLoanDoubleClick(Loan selectedLoan) {
        if (selectedLoan == null) {
            return;
        }

        tableViewItem.refresh();
        boolean result = userService.payLoan(selectedLoan.getIsbn());

        if (result) {
            handleSuccessfulReturn(selectedLoan);
        } else {
            showErrorAlert(
                    "Something went wrong",
                    "The item was not returned !"
            );
        }
    }

    private void handleSuccessfulReturn(Loan selectedLoan) {
        setLoans();
        setTableLoans();

        showInfoAlert(
                "Item returned",
                "Item " + selectedLoan.getTitle() + " returned successfully."
        );

        userService.checkItemInWaitingList(selectedLoan.getItem());
    }

    // ------------------------------------------------------------------------
    //  Handlers: Fines table
    // ------------------------------------------------------------------------

    private void handleFineDoubleClick(Loan selectedLoan) {
        if (selectedLoan == null) {
            showErrorAlert(
                    "Something went wrong",
                    "The item was not returned! Please try again."
            );
            return;
        }

        boolean result = userService.payFine(selectedLoan.getIsbn());
        if (result) {
            handleSuccessfulFinePayment(selectedLoan);
        }
    }

    private void handleSuccessfulFinePayment(Loan selectedLoan) {
        showInfoAlert(
                "Payment Successful",
                "The fine for this item: '" + selectedLoan.getItem().getTitle() + "' has been paid successfully."
        );

        setTableLoans();
        setTableFines();
        refreshAllTables();
        userService.checkItemInWaitingList(selectedLoan.getItem());
    }

    // ------------------------------------------------------------------------
    //  Setup: Search & Filter
    // ------------------------------------------------------------------------

    private void setUpSearchFilter() {
        ObservableList<Item> observableList =
                FXCollections.observableArrayList(userService.getLibraryItems());
        FilteredList<Item> filtered = new FilteredList<>(observableList, p -> true);

        searchField.textProperty().addListener((obs, oldV, newV) ->
                filtered.setPredicate(item -> matchesSearchFilter(item, newV))
        );

        SortedList<Item> sorted = new SortedList<>(filtered);
        sorted.comparatorProperty().bind(tableViewItem.comparatorProperty());
        tableViewItem.setItems(sorted);
    }

    private boolean matchesSearchFilter(Item item, String filterText) {
        if (filterText == null || filterText.isEmpty()) {
            return true;
        }

        String lower = filterText.toLowerCase().trim();

        boolean matchTitle = item.getTitle() != null && item.getTitle().toLowerCase().contains(lower);
        boolean matchIsbn = item.getIsbn() != null && item.getIsbn().toLowerCase().contains(lower);

        boolean matchAuthor = false;
        boolean matchArtist = false;

        if (item instanceof Book b) {
            matchAuthor = b.getAuthor() != null && b.getAuthor().toLowerCase().contains(lower);
        } else if (item instanceof CD cd) {
            matchArtist = cd.getArtist() != null && cd.getArtist().toLowerCase().contains(lower);
        }

        return matchTitle || matchIsbn || matchAuthor || matchArtist;
    }

    // ------------------------------------------------------------------------
    //  Alerts helpers
    // ------------------------------------------------------------------------

    private void showInfoAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void showErrorAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private Alert showConfirmationAlert(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        return alert;
    }

    // ------------------------------------------------------------------------
    //  Existing methods (unchanged logic)
    // ------------------------------------------------------------------------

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
    public void setVisibaleTableViewItemPane(ActionEvent event){
        setLabelMsgsgFine();
        tableViewItem.setVisible(true);
        tableLoans.setVisible(false);
        tableFines.setVisible(false);
    }

    /**
     * Shows the loans table and hides items and fines tables.
     */
    @FXML
    public void setVisibaleTableViewLoanPane(ActionEvent event) {
        tableViewItem.setVisible(false);
        tableLoans.setVisible(true);
        tableFines.setVisible(false);
        setTableLoans();
    }

    /**
     * Shows the fines table and hides items and loans tables.
     */
    @FXML
    public void setVisibaleTableViewFinesPane(ActionEvent event) {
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
    public void setLabelMsgsgFine() {
        userService.checkAndUpdateOverdue(this.user);
        if (this.user.getStatus() == UserStatus.BLOCKED) {
            tableViewItem.setDisable(true);
            labelMsgFine.setText("You currently have overdue items. Please return them before borrowing new ones.");
        } else {
            tableViewItem.setDisable(false);
            labelMsgFine.setText("");
        }
    }

    public void setupLoanRowFactory() {
        tableLoans.setRowFactory(tv -> new TableRow<Loan>() {
            @Override
            protected void updateItem(Loan loan, boolean empty) {
                super.updateItem(loan, empty);

                if (loan == null || empty) {
                    setDisable(false);
                    setStyle("");
                    return;
                }

                if (loan.getUser().getStatus() == UserStatus.BLOCKED) {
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