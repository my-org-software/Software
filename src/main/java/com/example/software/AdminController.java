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

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class AdminController {

    /**
     * Service layer used for handling admin-related operations.
     */
    private AdminService adminService = new AdminService(AppContext.repo);

    // ---------------------- FXML UI ELEMENTS ----------------------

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
    private TextField isbn;

    @FXML
    private TextField isbn1;

    @FXML
    private Label labelName;

    @FXML
    private Pane paneBook;

    @FXML
    private Pane paneCd;

    @FXML
    private Pane editItemPane;

    @FXML
    private TextField title;

    @FXML
    private TextField searchTextField;

    @FXML
    private Label infoTxtAdd;

    @FXML
    private Pane udePaneBook;

    @FXML
    private Pane udePaneCD;

    @FXML
    private Pane uedBtnsPane;

    // ---------------------- TABLE COLUMNS ----------------------

    @FXML
    private TableColumn<Item, Category> typeColumn;

    @FXML
    private TableColumn<Item, String> isbnColumn;

    @FXML
    private TableColumn<Item, String> titleColumn;

    @FXML
    private TableColumn<Item, String> authorColumn;

    @FXML
    private TableColumn<Item, Status> statusTableColumn;

    @FXML
    private TableColumn<Item, String> artistColumn;

    @FXML
    private TableColumn<Item, LocalDate> dueDateColumn;

    @FXML
    private TableView<Item> tableViewBooks;

    private Book locatedBook = null;
    private CD locatedCD = null;

    @FXML
    private Label labelNumOfBorrowItem;

    @FXML
    private ComboBox<Category> typeCombo;

    @FXML
    private Pane displayUsersPane;

    @FXML
    private TableView<User> tableViewUsers;

    @FXML
    private TableColumn<User, String> fullName;

    @FXML
    private TableColumn<User, String> userName;

    @FXML
    private TableColumn<User, String> email;

    @FXML
    private TableColumn<User, String> balance;

    @FXML
    private TableColumn<User, String> state;

    @FXML
    private Label labelMsg;

    @FXML
    private TextField titleCd;

    @FXML
    private TextField isbnCD;

    private static final String CD_NOT_FOUND="CD Not Found";

    private ObservableList<Item> observableItems =
            FXCollections.observableArrayList(adminService.getAllItems());

    private static final String THIS_ACTION_CANNOT_BE_UNDONE = "This action cannot be undone.";
    private static final String DELETE_CONFIRMATION = "Delete Confirmation";
    private static final String BOOK_NOT_FOUND = "Book Not Found";

    // ---------------------- INITIALIZATION ----------------------

    public void initialize() {

        fullName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        userName.setCellValueFactory(new PropertyValueFactory<>("userName"));
        email.setCellValueFactory(new PropertyValueFactory<>("email"));
        balance.setCellValueFactory(new PropertyValueFactory<>("balance"));
        state.setCellValueFactory(new PropertyValueFactory<>("Status"));

        typeCombo.getItems().addAll(Category.BOOK, Category.CD);

        updateUserCountLabel();
        setNumberOfItems();

        typeColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        isbnColumn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));

        authorColumn.setCellValueFactory(cellData -> {
            Item item = cellData.getValue();
            if (item instanceof Book book) {
                return new SimpleStringProperty(book.getAuthor());
            }
            return new SimpleStringProperty("");
        });

        statusTableColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        artistColumn.setCellValueFactory(cellData -> {
            Item item = cellData.getValue();
            if (item instanceof CD cd) {
                return new SimpleStringProperty(cd.getArtist());
            }
            return new SimpleStringProperty("");
        });

        dueDateColumn.setCellValueFactory(cellData -> {
            Item item = cellData.getValue();
            if (Status.BORROWED.equals(item.getStatus())) {
                return new SimpleObjectProperty<>(item.getDueDate());
            }
            return new SimpleObjectProperty<>(null);
        });

        tableViewUsers.setOnMouseClicked(mouseEvent -> {
            if (mouseEvent.getClickCount() == 2) {
                User user = tableViewUsers.getSelectionModel().getSelectedItem();
                if (user != null) {
                    handleUserDoubleClick(user);
                }
            }
        });
    }

    // ---------------------- TABLE HELPERS ----------------------

    public void setTableViewBooks() {
        observableItems.setAll(adminService.getAllItems());
        tableViewBooks.setItems(observableItems);
    }

    public void setTableUsers() {
        ObservableList<User> observableUser =
                FXCollections.observableArrayList(adminService.getUsers());
        tableViewUsers.setItems(observableUser);
    }

    // ---------------------- NAVIGATION / DASHBOARD ----------------------

    public void logOut(MouseEvent event) {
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

    @FXML
    public void setDashboardPane(MouseEvent event) {
        event.consume();
        labelMsg.setText("Welcome To Dashboard");
        resetAdminPage();
        dashboardPane.setVisible(true);
        setTableViewBooks();
    }

    @FXML
    public void displayItemBorrowed(MouseEvent event) {
        event.consume();
        ObservableList<Item> observableItem =
                FXCollections.observableArrayList(adminService.getBorrowedItems());
        tableViewBooks.setItems(observableItem);
    }

    public void setNumberOfItems() {
        labelTotaleBook.setText("Books :" + adminService.getAllItems().stream()
                .filter(Book.class::isInstance)
                .count());
        labelTotaleCD.setText("CDs :" + adminService.getAllItems().stream()
                .filter(CD.class::isInstance)
                .count());
        labelNumOfBorrowItem.setText(adminService.getNumberOfBorrowedItems());
    }

    public void resetAdminPage() {
        formAddItem.setVisible(false);
        editItemPane.setVisible(false);
        dashboardPane.setVisible(false);
        displayUsersPane.setVisible(false);
    }

    @FXML
    public void displayUsers(MouseEvent event) {
        event.consume();
        labelMsg.setText("Unregistered Users");
        resetAdminPage();
        List<User> users = adminService.getUsers();
        ObservableList<User> observableUsers = FXCollections.observableArrayList(users);
        tableViewUsers.setItems(observableUsers);
        displayUsersPane.setVisible(true);
    }

    // ---------------------- ADD ITEM (BOOK / CD) ----------------------

    @FXML
    public void displayFormAddItem(MouseEvent event) {
        event.consume();
        labelMsg.setText("Add Item");
        resetAdminPage();
        formAddItem.setVisible(true);
        infoTxtAdd.setText("");
        this.title.clear();
        this.isbn.clear();
        this.author.clear();
        this.titleCd.clear();
        this.artist.clear();
        this.isbnCD.clear();
        paneCd.setVisible(false);
        paneBook.setVisible(true);
    }

    @FXML
    public void addBook(MouseEvent event) {
        event.consume();
        String titleText = this.title.getText();
        String isbnText = this.isbn.getText();
        String authorText = this.author.getText();

        boolean success = adminService.addBook(titleText, isbnText, authorText);
        if (success) {
            infoTxtAdd.setTextFill(Color.GREEN);
            infoTxtAdd.setText("Book Added");
            this.title.clear();
            this.author.clear();
            this.isbn.clear();
            setNumberOfItems();
        } else {
            infoTxtAdd.setTextFill(Color.RED);
            infoTxtAdd.setText("Invalid data or ISBN exists");
        }
    }

    @FXML
    public void addCD(MouseEvent event) {
        event.consume();
        String titleCdText = this.titleCd.getText();
        String isbnCDText = this.isbnCD.getText();
        String artistText = this.artist.getText();

        boolean success = adminService.addCD(titleCdText, artistText, isbnCDText);
        if (success) {
            infoTxtAdd.setTextFill(Color.GREEN);
            infoTxtAdd.setText("CD Added");
            this.titleCd.clear();
            this.isbnCD.clear();
            this.artist.clear();
            setNumberOfItems();
        } else {
            infoTxtAdd.setTextFill(Color.RED);
            infoTxtAdd.setText("Invalid data or ISBN exists");
        }
    }

    @FXML
    public void bookBtnClick(MouseEvent event) {
        event.consume();
        paneBook.setVisible(true);
        paneCd.setVisible(false);
    }

    @FXML
    public void cdBtnClick(MouseEvent event) {
        event.consume();
        paneCd.setVisible(true);
        paneBook.setVisible(false);
    }

    // ---------------------- EDIT ITEM FLOW ----------------------

    @FXML
    public void editItem(MouseEvent event) {
        event.consume();
        labelMsg.setText("Edit Item");
        setEditPaneDefult();
    }

    public void setEditPaneDefult() {
        resetAdminPage();
        editItemPane.setVisible(true);
        emptyIsbn.setText("");
        udePaneBook.setVisible(false);
        uedBtnsPane.setVisible(false);
        udePaneCD.setVisible(false);
        searchTextField.clear();
    }

    @FXML
    public void editInfoItem(ActionEvent event) {
        hidePane();
        String searchIsbnItem = searchTextField.getText();
        Category typeSelected = typeCombo.getValue();

        if (searchIsbnItem.isEmpty()) {
            showEmptyIsbnError("Please Enter Item ISBN");
            return;
        }
        if (typeSelected == null) {
            showEmptyIsbnError("Please Select Item Category");
            return;
        }

        switch (typeSelected) {
            case BOOK -> handleEditBook(searchIsbnItem);
            case CD -> handleEditCd(searchIsbnItem);
            default -> showEmptyIsbnError("Something went wrong !!");
        }
    }


    private void handleEditBook(String isbn) {
        locatedBook = adminService.findBookByIsbn(isbn);
        if (locatedBook == null) {
            showEmptyIsbnError("This book is not available");
            return;
        }

        emptyIsbn.setText("Book Information");
        emptyIsbn.setTextFill(Color.GREEN);
        udePaneBook.setVisible(true);
        udePaneCD.setVisible(false);
        uedBtnsPane.setVisible(true);

        eduTitleBook.setText(locatedBook.getTitle());
        eduAuthorBook.setText(locatedBook.getAuthor());
        eduIsbnBook.setText(locatedBook.getIsbn());
    }

    private void handleEditCd(String isbn) {
        locatedCD = adminService.findCDByIsbn(isbn);
        if (locatedCD == null) {
            showEmptyIsbnError("This CD is not available");
            return;
        }

        emptyIsbn.setText("CD Information");
        emptyIsbn.setTextFill(Color.GREEN);

        udePaneBook.setVisible(false);
        udePaneCD.setVisible(true);
        uedBtnsPane.setVisible(true);

        eduTitleCD.setText(locatedCD.getTitle());
        eduIsbnCD.setText(locatedCD.getIsbn());
        eduArtistCd.setText(locatedCD.getArtist());
    }

    // ---------------------- DELETE ITEM ----------------------

    @FXML
    public void deleteItem(MouseEvent event) {
        event.consume();
        Category type = typeCombo.getValue();
        if (type == Category.BOOK) {
            handleDeleteBook();
        } else if (type == Category.CD) {
            handleDeleteCd();
        }
    }

    private void handleDeleteBook() {
        if (locatedBook == null) {
            showEmptyIsbnError(BOOK_NOT_FOUND);
            return;
        }

        boolean confirmed = showConfirmation(
                DELETE_CONFIRMATION,
                "Are you sure you want to delete this book?",
                THIS_ACTION_CANNOT_BE_UNDONE
        );

        if (confirmed) {
            boolean success = adminService.deleteBook(locatedBook.getIsbn());
            if (success) {
                setNumberOfItems();
            }
        }
        setEditPaneDefult();
    }

    private void handleDeleteCd() {
        if (locatedCD == null) {
            showEmptyIsbnError(CD_NOT_FOUND);
            return;
        }

        boolean confirmed = showConfirmation(
                DELETE_CONFIRMATION,
                "Are you sure you want to delete this cd?",
                THIS_ACTION_CANNOT_BE_UNDONE
        );

        if (confirmed) {
            boolean success = adminService.deleteCD(locatedCD.getIsbn());
            if (success) {
                setNumberOfItems();
            }
        }
        setEditPaneDefult();
    }

    // ---------------------- UPDATE ITEM ----------------------

    @FXML
    public void updateItemBtnClick(MouseEvent event) {
        event.consume();
        try {
            Category type = typeCombo.getValue();
            if (type == Category.BOOK) {
                updateBook();
            } else if (type == Category.CD) {
                updateCd();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void updateBook() {
        if (locatedBook == null) {
            showEmptyIsbnError(BOOK_NOT_FOUND);
            return;
        }

        String newTitle = eduTitleBook.getText();
        String newAuthor = eduAuthorBook.getText();
        String newIsbn = eduIsbnBook.getText();

        String oldBookDetails = formatBookDetails(
                locatedBook.getTitle(),
                locatedBook.getAuthor(),
                locatedBook.getIsbn()
        );
        String newBookDetails = formatBookDetails(newTitle, newAuthor, newIsbn);

        Optional<ButtonType> result =
                showUpdateConfirmation("Update Book", oldBookDetails, newBookDetails);

        if (isYes(result)) {
            String updateResult = adminService.updateBook(locatedBook, newTitle, newAuthor, newIsbn);
            handleUpdateResult(updateResult, "book");
            setTableViewBooks();
        } else if (isNo(result)) {
            showInfoAlert("Update Not Successful", "The book was not updated.");
        }
        setEditPaneDefult();
    }

    private void updateCd() {
        if (locatedCD == null) {
            showEmptyIsbnError(CD_NOT_FOUND);
            return;
        }

        String newIsbnCd = eduIsbnCD.getText();
        String newArtist = eduArtistCd.getText();
        String newTitleCd = eduTitleCD.getText();

        String oldCDDetails = formatCdDetails(
                locatedCD.getTitle(),
                locatedCD.getArtist(),
                locatedCD.getIsbn()
        );
        String newCDDetails = formatCdDetails(newTitleCd, newArtist, newIsbnCd);

        Optional<ButtonType> result =
                showUpdateConfirmation("Update CD", oldCDDetails, newCDDetails);

        if (isYes(result)) {
            String updateResult = adminService.updateCD(locatedCD, newTitleCd, newArtist, newIsbnCd);
            handleUpdateResult(updateResult, "cd");
        } else if (isNo(result)) {
            showInfoAlert("Update Not Successful", "The CD was not updated.");
        }
        setEditPaneDefult();
    }

    // ---------------------- SMALL HELPERS ----------------------

    private void hidePane() {
        udePaneCD.setVisible(false);
        uedBtnsPane.setVisible(false);
        udePaneBook.setVisible(false);
    }

    @FXML
    public void setLabelNumBookCd(int size) {
        labelTotaleBook.setText(size + "");
    }

    @FXML
    public void setLabelNumOfUser(int size) {
        numOfUserLabel.setText(size + "");
    }

    private void showEmptyIsbnError(String message) {
        emptyIsbn.setText(message);
        emptyIsbn.setTextFill(Color.RED);
        udePaneCD.setVisible(false);
        udePaneBook.setVisible(false);
        uedBtnsPane.setVisible(false);
    }

    private boolean showConfirmation(String title, String header, String content) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    private void showInfoAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void showErrorAlert(String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void handleUpdateResult(String updateResult, String itemType) {
        if ("SUCCESS".equals(updateResult)) {
            showInfoAlert("Update Successful",
                    "The " + itemType.toUpperCase() + " was updated successfully!");
        } else if ("NO_CHANGES".equals(updateResult)) {
            showInfoAlert("No Changes", "You did not make any changes!");
        } else if ("NOT_FOUND".equals(updateResult)) {
            if ("book".equalsIgnoreCase(itemType)) {
                showEmptyIsbnError(BOOK_NOT_FOUND);
            } else {
                showEmptyIsbnError(CD_NOT_FOUND);
            }
        } else {
            showErrorAlert("Unexpected update result: " + updateResult);
        }
    }

    private Optional<ButtonType> showUpdateConfirmation(String title,
                                                        String oldDetails,
                                                        String newDetails) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setHeaderText("Confirm Update");
        alert.setContentText("Are you sure you want to update this item's information?\n\n"
                + "FROM:\t" + oldDetails + "\n\nTO:  \t" + newDetails);

        ButtonType yesButton = new ButtonType("Yes");
        ButtonType noButton = new ButtonType("No");
        alert.getButtonTypes().setAll(yesButton, noButton);

        return alert.showAndWait();
    }

    private boolean isYes(Optional<ButtonType> result) {
        return result.isPresent() && "Yes".equals(result.get().getText());
    }

    private boolean isNo(Optional<ButtonType> result) {
        return result.isPresent() && "No".equals(result.get().getText());
    }

    private String formatBookDetails(String title, String author, String isbn) {
        return String.format("Title: %s\tAuthor: %s\tISBN: %s\t", title, author, isbn);
    }

    private String formatCdDetails(String title, String artist, String isbn) {
        return String.format("Title: %s\tArtist: %s\tISBN: %s\t", title, artist, isbn);
    }

    private void handleUserDoubleClick(User user) {
        if (user.getStatus().equals(UserStatus.INACTIVE)) {
            boolean confirmed = showConfirmation(
                    DELETE_CONFIRMATION,
                    "Are you sure you want to delete this User?",
                    THIS_ACTION_CANNOT_BE_UNDONE
            );
            if (confirmed) {
                showInfoAlert("Delete User Successfully",
                        "The User: " + user.getFullName() + " has been successfully removed");
                adminService.deleteUser(user);
                updateUserCountLabel();
                setTableUsers();
            }
        } else if (user.getStatus().equals(UserStatus.ACTIVE)) {
            showInfoAlert("Deletion Failed",
                    "The user could not be deleted because they have pending loans.");
        } else if (user.getStatus().equals(UserStatus.BLOCKED)) {
            showInfoAlert("Deletion Failed",
                    "Unable to delete the user. They still have active fines.");
        } else {
            showErrorAlert("An unexpected error has occurred");
        }
    }

    private void updateUserCountLabel() {
        int count = (int) AppContext.repo.getPersons().stream()
                .filter(User.class::isInstance)
                .count();
        numOfUserLabel.setText(Integer.toString(count));
    }
}