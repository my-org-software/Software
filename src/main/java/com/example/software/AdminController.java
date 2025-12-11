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

    /**
     * The currently logged-in admin user.
     */
    private Admin admin;

// ---------------------- FXML UI ELEMENTS ----------------------

    /**
     * Main dashboard pane for admin interface.
     */
    @FXML
    private Pane dashboardPane;

    /**
     * Pane containing the form for adding a new item (Book or CD).
     */
    @FXML
    private Pane formAddItem;

    /**
     * Label showing the total number of users in the system.
     */
    @FXML
    private Label numOfUserLabel;

    /**
     * Label showing the total number of books in the library.
     */
    @FXML
    private Label labelTotaleBook;

    /**
     * Label showing the total number of CDs in the library.
     */
    @FXML
    private Label labelTotaleCD;

    /**
     * Text field for entering or displaying the CD artist (edit/update section).
     */
    @FXML
    private TextField eduArtistCd;

    /**
     * Text field for entering or displaying the book author (edit/update section).
     */
    @FXML
    private TextField eduAuthorBook;

    /**
     * Text field for entering or displaying the CD author (edit/update section).
     */
    @FXML
    private TextField eduAuthorCD;

    /**
     * Text field for entering or displaying the book ISBN (edit/update section).
     */
    @FXML
    private TextField eduIsbnBook;

    /**
     * Text field for entering or displaying the CD ISBN (edit/update section).
     */
    @FXML
    private TextField eduIsbnCD;

    /**
     * Text field for entering or displaying the book title (edit/update section).
     */
    @FXML
    private TextField eduTitleBook;

    /**
     * Text field for entering or displaying the CD title (edit/update section).
     */
    @FXML
    private TextField eduTitleCD;

    /**
     * Label used to show validation message when ISBN is empty.
     */
    @FXML
    private Label emptyIsbn;

    @FXML
    private TextField artist;

    @FXML
    private TextField author;

    /**
     * Text field for entering ISBN when adding a new book or CD.
     */
    @FXML
    private TextField isbn;

    /**
     * Additional ISBN input field used for edit/update operations.
     */
    @FXML
    private TextField isbn1;

    /**
     * Label displaying the admin's name.
     */
    @FXML
    private Label labelName;

    /**
     * Pane containing book-related UI elements.
     */
    @FXML
    private Pane paneBook;

    /**
     * Pane containing CD-related UI elements.
     */
    @FXML
    private Pane paneCd;

    /**
     * Pane used for editing items (books or CDs).
     */
    @FXML
    private Pane editItemPane;

    /**
     * Text field for entering the title of an item.
     */
    @FXML
    private TextField title;

    /**
     * Search bar used to search books or CDs in the table.
     */
    @FXML
    private TextField searchTextField;

    /**
     * Label used to display information or status messages after adding an item.
     */
    @FXML
    private Label InfoTxt_Add;

    /**
     * Pane containing UI components related to updating book information.
     */
    @FXML
    private Pane udePaneBook;

    /**
     * Pane containing UI components related to updating CD information.
     */
    @FXML
    private Pane udePaneCD;

    /**
     * Pane containing update/delete buttons for managing items.
     */
    @FXML
    private Pane uedBtnsPane;

// ---------------------- TABLE COLUMNS ----------------------

    /**
     * Table column displaying the item category (Book or CD).
     */
    @FXML
    private TableColumn<Item, Category> TypeCol;

    /**
     * Table column displaying the ISBN of items.
     */
    @FXML
    private TableColumn<Item, String> ISBCol;

    /**
     * Table column displaying the title of items.
     */
    @FXML
    private TableColumn<Item, String> TitleCol;

    /**
     * Table column displaying the author of books.
     */
    @FXML
    private TableColumn<Item, String> AuthorCol;

    /**
     * Table column displaying the availability status of each item.
     */
    @FXML
    private TableColumn<Item, Status> StatusCol;

    /**
     * Table column displaying the artist name for CDs.
     */
    @FXML
    private TableColumn<Item, String> ArtistCol;

    /**
     * Table column displaying the due date for borrowed items.
     */
    @FXML
    private TableColumn<Item, LocalDate> DueDateCol;

    /**
     * Table view displaying all items (books and CDs).
     */
    @FXML
    private TableView<Item> tableViewBooks;

    /**
     * Holds the currently selected book when performing search or edit operations.
     */
    private Book LocatedBook = null;
    private CD LocatedCD = null;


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

    private static final String THIS_ACTION_CANNOT_BE_UNDONE ="This action cannot be undone.";

    private static final String DELETE_CONFIRMATION ="Delete Confirmation";
    /**
     * Initializes the admin dashboard table by configuring all table columns.
     * <p>
     * This method sets up the cell value factories for each column in the table view.
     * It handles both {@link Book} and {@link CD} objects, ensuring that the correct
     * values (author, artist, due date, etc.) are displayed depending on the item type.
     * </p>
     *
     * <ul>
     *   <li><strong>TypeCol</strong> – Displays the item category (Book or CD).</li>
     *   <li><strong>ISBCol</strong> – Displays the ISBN number.</li>
     *   <li><strong>TitleCol</strong> – Displays the title of the item.</li>
     *   <li><strong>AuthorCol</strong> – Displays the author (books only).</li>
     *   <li><strong>StatusCol</strong> – Displays the borrow status (available/borrowed).</li>
     *   <li><strong>ArtistCol</strong> – Displays the artist (CDs only).</li>
     *   <li><strong>DueDateCol</strong> – Displays due date only if the item is borrowed.</li>
     * </ul>
     *
     * <p>
     * This method is automatically invoked by JavaFX after the FXML components are loaded.
     * </p>
     */
    public void initialize() {

        fullName.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        userName.setCellValueFactory(new PropertyValueFactory<>("userName"));
        email.setCellValueFactory(new PropertyValueFactory<>("email"));
        balance.setCellValueFactory(new PropertyValueFactory<>("balance"));
        state.setCellValueFactory(new PropertyValueFactory<>("Status"));

        typeCombo.getItems().addAll(Category.Book, Category.CD);
        numOfUserLabel.setText(Integer.toString((int) AppContext.repo.getPersons().stream()
                .filter(p -> p instanceof User)
                .count()));
        setNumberOfItems();
        TypeCol.setCellValueFactory(new PropertyValueFactory<>("category"));
        ISBCol.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        TitleCol.setCellValueFactory(new PropertyValueFactory<>("title"));
        AuthorCol.setCellValueFactory(cellData -> { //here we specify that if the item is a book then get the author
            Item item = cellData.getValue();
            if (item instanceof Book book) {
                return new SimpleStringProperty(book.getAuthor());
            }                                                                                       //we do this because java gives an error when the item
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

        DueDateCol.setCellValueFactory(cellData -> {
            Item item = cellData.getValue();
            if (Status.borrowed.equals(item.getStatus())) {
                return new SimpleObjectProperty<>(item.getDueDate());
            } else {
                return new SimpleObjectProperty<>(null);
            }
        });
        tableViewUsers.setOnMouseClicked(mouseEvent ->  {

            if (mouseEvent.getClickCount() == 2) {
                User user = tableViewUsers.getSelectionModel().getSelectedItem();
                Alert alert;
                if (user.getStatus().equals(UserStatus.INACTIVE)) {
                    alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle(DELETE_CONFIRMATION);
                    alert.setHeaderText("Are you sure you want to delete this User?");
                    alert.setContentText(THIS_ACTION_CANNOT_BE_UNDONE);
                    Optional<ButtonType> result = alert.showAndWait();
                    if (result.isPresent() && result.get() == ButtonType.OK) {
                        javafx.scene.control.Alert alert1 = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                        alert1.setTitle("Delete User Successfully");
                        alert1.setHeaderText(null);
                        alert1.setContentText("The User: " + user.getFullName() + " has been successfully removed");
                        alert1.showAndWait();
                        adminService.deleteUser(user);
                        numOfUserLabel.setText(Integer.toString((int) AppContext.repo.getPersons().stream()
                                .filter(p -> p instanceof User)
                                .count()));
                        setTableUsers();
                    }
                } else if(user.getStatus().equals(UserStatus.ACTIVE)) {
                    javafx.scene.control.Alert ale = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                    ale.setTitle("Deletion Failed");
                    ale.setHeaderText(null);
                    ale.setContentText("The user could not be deleted because they have pending loans.");
                    ale.showAndWait();
                } else if (user.getStatus().equals(UserStatus.BLOCKED)) {
                    javafx.scene.control.Alert ale = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                    ale.setTitle("Deletion Failed");
                    ale.setHeaderText(null);
                    ale.setContentText("Unable to delete the user. They still have active fines.");
                    ale.showAndWait();
                }else {
                    javafx.scene.control.Alert ale = new javafx.scene.control.Alert(Alert.AlertType.ERROR);
                    ale.setTitle("An error occurred");
                    ale.setHeaderText(null);
                    ale.setContentText("An unexpected error has occurred");
                    ale.showAndWait();
                }
            }
        });

    }

    /**
     * Sets the currently logged-in admin user and updates the UI accordingly.
     * <p>
     * When an admin is provided, the method updates the welcome label
     * to display the admin's full name. If {@code admin} is null, the label is left unchanged.
     * </p>
     *
     * @param admin the {@link Admin} object representing the active logged-in user
     */
    public void setCurrentAdmin(Admin admin) {
        this.admin = admin;
        if (admin != null) {
            labelName.setText("Welcome, " + admin.getFullName());
        }
    }

    /**
     * Loads all books from the admin service and displays them in the table view.
     * <p>
     * The method retrieves the list of books from {@link AdminService},
     * wraps them in an {@link ObservableList}, and assigns the data to the
     * {@code tableViewBooks} component. This ensures the table is updated
     * whenever books are added, removed, or modified.
     * </p>
     */

    private ObservableList<Item> observableItems = FXCollections.observableArrayList(adminService.getAllItems());

    public void setTableViewBooks() {
        observableItems.setAll(adminService.getAllItems());
        tableViewBooks.setItems(observableItems);
    }
    public void setTableUsers() {
        ObservableList<User> observableUser= FXCollections.observableArrayList(adminService.getUsers());
        tableViewUsers.setItems(observableUser);
    }

    /**
     * Logs out the current admin and redirects the user back to the login page.
     * <p>
     * This method performs the following actions:
     * </p>
     * <ul>
     *   <li>Clears the current admin session by calling {@link #setCurrentAdmin(Admin)} with {@code null}.</li>
     *   <li>Loads the login FXML page and applies required CSS stylesheets.</li>
     *   <li>Replaces the current window scene with the login screen.</li>
     * </ul>
     *
     * <p>
     * If an error occurs while loading the FXML file, it is caught and printed to the console.
     * </p>
     *
     * @param event the mouse event triggered by clicking the logout button
     * @throws IOException if the login FXML file cannot be loaded
     */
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
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Displays the form used for adding a new item (Book or CD) and hides other UI sections.
     * <p>
     * This method performs the following actions:
     * </p>
     * <ul>
     *   <li>Shows the item-addition form pane.</li>
     *   <li>Hides the item-editing pane and the main dashboard pane.</li>
     *   <li>Clears any previous status messages related to adding items.</li>
     *   <li>Resets input fields such as title, ISBN, and author.</li>
     * </ul>
     *
     * @param event the mouse event triggered when the user selects the “Add Item” option
     * @throws IOException reserved for future use if FXML loading is added later
     */
    @FXML
    public void displayFormAddItem(MouseEvent event) throws IOException {
        labelMsg.setText("Add Item");
        resetAdminPage();
        formAddItem.setVisible(true);
        InfoTxt_Add.setText("");
        this.title.clear();
        this.isbn.clear();
        this.author.clear();
        this.titleCd.clear();
        this.artist.clear();
        this.isbnCD.clear();
        paneCd.setVisible(false);
        paneBook.setVisible(true);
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
        String title = this.title.getText();
        String isbn = this.isbn.getText();
        String author = this.author.getText();

        boolean success = adminService.addBook(title, isbn, author);
        if (success) {
            InfoTxt_Add.setTextFill(Color.GREEN);
            InfoTxt_Add.setText("Book Added");
            this.title.clear();
            this.author.clear();
            this.isbn.clear();
            setNumberOfItems();
        } else {
            InfoTxt_Add.setTextFill(Color.RED);
            InfoTxt_Add.setText("Invalid data or ISBN exists");
        }
    }

    @FXML
    private TextField titleCd;
    @FXML
    private TextField isbnCD;


    public void addCD(MouseEvent event) throws IOException {
        String title = this.titleCd.getText();
        String isbnCD = this.isbnCD.getText();
        String artist = this.artist.getText();

        boolean success = adminService.addCD(title, artist, isbnCD);
        if (success) {
            InfoTxt_Add.setTextFill(Color.GREEN);
            InfoTxt_Add.setText("CD Added");
            this.titleCd.clear();
            this.isbnCD.clear();
            this.artist.clear();
            setNumberOfItems();
        } else {
            InfoTxt_Add.setTextFill(Color.RED);
            InfoTxt_Add.setText("Invalid data or ISBN exists");
        }

    }

    /**
     * Displays the book input section and hides the CD input section.
     * <p>
     * Triggered when the user selects the “Book” option while adding an item.
     * </p>
     *
     * @param event the mouse event that triggers this action
     * @throws IOException reserved for future use (no file loading currently performed)
     */
    @FXML
    public void bookBtnClick(MouseEvent event) throws IOException {
        paneBook.setVisible(true);
        paneCd.setVisible(false);
    }

    /**
     * Displays the CD input section and hides the book input section.
     * <p>
     * Triggered when the user selects the “CD” option while adding an item.
     * </p>
     *
     * @param event the mouse event that triggers this action
     * @throws IOException reserved for future use
     */
    @FXML
    public void cdBtnClick(MouseEvent event) throws IOException {
        paneCd.setVisible(true);
        paneBook.setVisible(false);
    }

    /**
     * Prepares the UI for editing an existing item by resetting the edit pane
     * to its default state.
     *
     * @param event the mouse event that triggers the edit action
     * @throws IOException reserved for future use
     */
    @FXML
    public void editItem(MouseEvent event) throws IOException {
        labelMsg.setText("Edit Item");
        setEditPaneDefult();
    }


    /**
     * Resets the edit item pane to its default state and hides other UI sections.
     * <p>
     * This method performs the following actions:
     * </p>
     * <ul>
     *   <li>Shows the edit pane and hides the dashboard and add-item form.</li>
     *   <li>Clears validation messages and input fields used for searching.</li>
     *   <li>Hides book-specific and CD-specific editing sub-panes.</li>
     *   <li>Hides update/delete button pane until an item is selected.</li>
     * </ul>
     */
    public void setEditPaneDefult() {
        resetAdminPage();
        editItemPane.setVisible(true);
        emptyIsbn.setText("");
        udePaneBook.setVisible(false);
        uedBtnsPane.setVisible(false);
        udePaneCD.setVisible(false);
        searchTextField.clear();
    }


    /**
     * Handles the selection or search of a book by its ISBN.
     * <p>
     * This method performs the following actions:
     * </p>
     * <ul>
     *   <li>Hides any currently displayed edit panes.</li>
     *   <li>Validates that the ISBN input field is not empty; if empty, displays an error message.</li>
     *   <li>Searches for a book using the {@link AdminService}.</li>
     *   <li>If the book is found, displays its information in the edit pane and shows update/delete buttons.</li>
     *   <li>If the book is not found, displays a message indicating it is unavailable.</li>
     * </ul>
     *
     * <p>
     * This method also sets the appropriate text color for messages:
     * red for errors and green for success.
     * </p>
     *
     * @param event the action event triggered when the user searches for a book
     * @throws IOException      if there is an error handling the FXML or input operations
     * @throws RuntimeException wraps any unexpected exceptions encountered during search
     */
    @FXML
    private void onItemBookSelected(ActionEvent event) throws IOException {
        try {
            hidePane();
            String isbnInput = searchTextField.getText();

            if (isbnInput.isEmpty()) {
                emptyIsbn.setText("Please Enter Book ID");
                emptyIsbn.setTextFill(Color.RED);
                udePaneCD.setVisible(false);
                udePaneBook.setVisible(false);
                uedBtnsPane.setVisible(false);
                return;
            }
            LocatedBook = adminService.findBookByIsbn(isbnInput);
            if (LocatedBook != null) {
                emptyIsbn.setText("Book Information");
                emptyIsbn.setTextFill(Color.GREEN);
                udePaneBook.setVisible(true);
                udePaneCD.setVisible(false);
                uedBtnsPane.setVisible(true);

                eduTitleBook.setText(LocatedBook.getTitle());
                eduAuthorBook.setText(LocatedBook.getAuthor());
                eduIsbnBook.setText(LocatedBook.getIsbn());
            } else {
                emptyIsbn.setText("This book is not available");
                emptyIsbn.setTextFill(Color.RED);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error: \n****\n" + e.getMessage());
        }
    }

    @FXML
    public void editInfoItem(ActionEvent event) throws IOException {
        try {
            hidePane();
            String searchIsbnItem = searchTextField.getText();
            Category typeSelected = typeCombo.getValue();
            if (searchIsbnItem.isEmpty()) {
                emptyIsbn.setText("Please Enter Item ISBN");
                emptyIsbn.setTextFill(Color.RED);
                udePaneCD.setVisible(false);
                udePaneBook.setVisible(false);
                uedBtnsPane.setVisible(false);
            } else if (typeSelected == null) {
                emptyIsbn.setText("Please Select Item Category");
                emptyIsbn.setTextFill(Color.RED);
                udePaneCD.setVisible(false);
                udePaneBook.setVisible(false);
                uedBtnsPane.setVisible(false);
            } else if (typeSelected == Category.Book) {
                LocatedBook = adminService.findBookByIsbn(searchIsbnItem);
                if (LocatedBook != null) {
                    emptyIsbn.setText("Book Information");
                    emptyIsbn.setTextFill(Color.GREEN);
                    udePaneBook.setVisible(true);
                    udePaneCD.setVisible(false);
                    uedBtnsPane.setVisible(true);

                    eduTitleBook.setText(LocatedBook.getTitle());
                    eduAuthorBook.setText(LocatedBook.getAuthor());
                    eduIsbnBook.setText(LocatedBook.getIsbn());
                } else {
                    emptyIsbn.setText("This book is not available");
                    emptyIsbn.setTextFill(Color.RED);
                }
            } else if (typeSelected == Category.CD) {
                LocatedCD = adminService.findCDByIsbn(searchIsbnItem);
                if (LocatedCD != null) {
                    emptyIsbn.setText("CD Information");
                    emptyIsbn.setTextFill(Color.GREEN);

                    udePaneBook.setVisible(false);
                    udePaneCD.setVisible(true);
                    uedBtnsPane.setVisible(true);

                    eduTitleCD.setText(LocatedCD.getTitle());
                    eduIsbnCD.setText(LocatedCD.getIsbn());
                    eduArtistCd.setText(LocatedCD.getArtist());
                } else {
                    emptyIsbn.setText("This CD is not available");
                    emptyIsbn.setTextFill(Color.RED);
                }
            } else {
                emptyIsbn.setText("Something went wrong !!");
                emptyIsbn.setTextFill(Color.RED);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void onItemCDSelected(ActionEvent event) throws IOException {
        try {
            String isbnInput = searchTextField.getText();
            hidePane();
            if (isbnInput.isEmpty()) {
                emptyIsbn.setText("Please Enter CD ID");
                udePaneCD.setVisible(false);
                udePaneBook.setVisible(false);
                uedBtnsPane.setVisible(false);
            }
            CD cd = adminService.findCDByIsbn(isbnInput);
            if (cd != null) {
                emptyIsbn.setText("CD Information");
                emptyIsbn.setTextFill(Color.GREEN);
                udePaneBook.setVisible(false);
                udePaneCD.setVisible(true);
                uedBtnsPane.setVisible(true);

                eduTitleCD.setText(cd.getTitle());
                eduArtistCd.setText(cd.getArtist());
                eduIsbnCD.setText(cd.getIsbn());
            } else {
                emptyIsbn.setText("This CD is not available");
                emptyIsbn.setTextFill(Color.RED);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    /**
     * Deletes the currently selected book from the system.
     * <p>
     * This method performs the following steps:
     * </p>
     * <ul>
     *   <li>Checks if a book is currently selected (LocatedBook).</li>
     *   <li>If a book is selected, displays a confirmation dialog to the user.</li>
     *   <li>If the user confirms, calls {@link AdminService#deleteBook(String)} to remove the book.</li>
     *   <li>Updates the displayed book count using {@link # setLabelNumBookCd(int)}.</li>
     *   <li>If no book is selected, shows an error message indicating "Book Not Found".</li>
     *   <li>Resets the edit pane to its default state after the operation.</li>
     * </ul>
     *
     * @param event the mouse event triggered when the user clicks the delete button
     * @throws IOException reserved for future use in case of FXML or file operations
     */
    @FXML
    public void deleteItem(MouseEvent event) throws IOException {
        try {
            if (typeCombo.getValue() == Category.Book) {
                if (LocatedBook != null) {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle(DELETE_CONFIRMATION);
                    alert.setHeaderText("Are you sure you want to delete this book?");
                    alert.setContentText(THIS_ACTION_CANNOT_BE_UNDONE);
                    Optional<ButtonType> result = alert.showAndWait();

                    if (result.isPresent() && result.get() == ButtonType.OK) {
                        boolean success = adminService.deleteBook(LocatedBook.getIsbn());
                        if (success) {
                            setNumberOfItems();
                        } else {
                            throw new RuntimeException("Delete Book Failed");
                        }
                    } else {
                        setEditPaneDefult();
                    }
                } else {
                    emptyIsbn.setText("Book Not Found");
                    emptyIsbn.setTextFill(Color.RED);
                }
                setEditPaneDefult();
            } else if (typeCombo.getValue()==Category.CD) {
                if (LocatedCD != null) {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle(DELETE_CONFIRMATION);
                    alert.setHeaderText("Are you sure you want to delete this cd?");
                    alert.setContentText(THIS_ACTION_CANNOT_BE_UNDONE);
                    Optional<ButtonType> result = alert.showAndWait();

                    if (result.isPresent() && result.get() == ButtonType.OK) {
                        boolean success = adminService.deleteCD(LocatedCD.getIsbn());
                        if (success) {
                            setNumberOfItems();
                        } else {
                            throw new RuntimeException("Delete Book Failed");
                        }
                    } else {
                        setEditPaneDefult();
                    }
                    setEditPaneDefult();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Updates the information of the currently selected book.
     * <p>
     * This method performs the following steps:
     * </p>
     * <ul>
     *   <li>Retrieves the new book information (title, author, ISBN) from the edit text fields.</li>
     *   <li>Displays a confirmation dialog showing the old and new book details.</li>
     *   <li>If the user confirms, calls {@link AdminService#updateBook(Book, String, String, String)} to update the book.</li>
     *   <li>Displays appropriate feedback alerts:
     *       <ul>
     *           <li>Success if the book was updated.</li>
     *           <li>No changes if the user did not modify any fields.</li>
     *           <li>Book not found if the selected book does not exist.</li>
     *       </ul>
     *   </li>
     *   <li>If the user cancels, displays an information alert indicating that the book was not updated.</li>
     *   <li>Resets the edit pane to its default state after the operation.</li>
     * </ul>
     *
     * <p>
     * This method also handles error messages by updating {@link #emptyIsbn} with red text if the book is not found.
     * </p>
     *
     * @param event the mouse event triggered when the user clicks the update button
     * @throws IOException reserved for future use in case of FXML or file operations
     */
    @FXML
    public void updateItemBtnClick(MouseEvent event) throws IOException {
        try {
            if (typeCombo.getValue() == Category.Book) {
                String newTitle = eduTitleBook.getText();
                String newAuthor = eduAuthorBook.getText();
                String newIsbn = eduIsbnBook.getText();
                if (LocatedBook != null) {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Update Book");
                    alert.setHeaderText("Confirm Update");

                    String oldBookDetails = String.format(
                            "Title: %s\tAuthor: %s\tISBN: %s\t",
                            LocatedBook.getTitle(), LocatedBook.getAuthor(), LocatedBook.getIsbn()
                    );
                    String newBookDetails = String.format(
                            "Title: %s\tAuthor: %s\tISBN: %s\t",
                            newTitle, newAuthor, newIsbn
                    );

                    alert.setContentText("Are you sure you want to update this book's information?\n\n"
                            + "FROM:\t" + oldBookDetails + "\n\nTO:  \t" + newBookDetails);

                    ButtonType yesButton = new ButtonType("Yes");
                    ButtonType noButton = new ButtonType("No");
                    alert.getButtonTypes().setAll(yesButton, noButton);

                    Optional<ButtonType> result = alert.showAndWait();
                    if (result.isPresent() && result.get() == yesButton) {
                        String updateResult = adminService.updateBook(LocatedBook, newTitle, newAuthor, newIsbn);
                        if ("SUCCESS".equals(updateResult)) {
                            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                            successAlert.setTitle("Update Successful");
                            successAlert.setHeaderText(null);
                            successAlert.setContentText("The book was updated successfully!");
                            successAlert.showAndWait();
                            setTableViewBooks();
                        } else if ("NO_CHANGES".equals(updateResult)) {
                            Alert noChangeAlert = new Alert(Alert.AlertType.INFORMATION);
                            noChangeAlert.setTitle("No Changes");
                            noChangeAlert.setHeaderText(null);
                            noChangeAlert.setContentText("You did not make any changes!");
                            noChangeAlert.showAndWait();
                        } else if ("NOT_FOUND".equals(updateResult)) {
                            emptyIsbn.setText("Book Not Found");
                            emptyIsbn.setTextFill(Color.RED);
                        }
                    } else if (result.isPresent() && result.get() == noButton) {
                        Alert failAlert = new Alert(Alert.AlertType.INFORMATION);
                        failAlert.setTitle("Update Not Successful");
                        failAlert.setHeaderText(null);
                        failAlert.setContentText("The book was not updated.");
                        failAlert.showAndWait();
                    }

                    setEditPaneDefult();
                } else {
                    emptyIsbn.setText("Book Not Found");
                    emptyIsbn.setTextFill(Color.RED);
                }
            } else if (typeCombo.getValue() == Category.CD) {
                String newIsbnCd = eduIsbnCD.getText();
                String newArtist = eduArtistCd.getText();
                String newTitleCd = eduTitleCD.getText();

                if (LocatedCD != null) {
                    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Update CD");
                    alert.setHeaderText("Confirm Update");

                    String oldCDDetails = String.format(
                            "Title: %s\tArtist: %s\tISBN: %s\t",
                            LocatedCD.getTitle(), LocatedCD.getArtist(), LocatedCD.getIsbn()
                    );
                    String newCDkDetails = String.format(
                            "Title: %s\tArtist: %s\tISBN: %s\t",
                            newTitleCd, newArtist, newIsbnCd
                    );

                    alert.setContentText("Are you sure you want to update this CD's information?\n\n"
                            + "FROM:\t" + oldCDDetails + "\n\nTO:  \t" + newCDkDetails);

                    ButtonType yesButton = new ButtonType("Yes");
                    ButtonType noButton = new ButtonType("No");
                    alert.getButtonTypes().setAll(yesButton, noButton);

                    Optional<ButtonType> result = alert.showAndWait();
                    if (result.isPresent() && result.get() == yesButton) {
                        String updateResult = adminService.updateCD(LocatedCD, newTitleCd, newArtist, newIsbnCd);
                        if ("SUCCESS".equals(updateResult)) {
                            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                            successAlert.setTitle("Update Successful");
                            successAlert.setHeaderText(null);
                            successAlert.setContentText("The CD was updated successfully!");
                            successAlert.showAndWait();
                        } else if ("NO_CHANGES".equals(updateResult)) {
                            Alert noChangeAlert = new Alert(Alert.AlertType.INFORMATION);
                            noChangeAlert.setTitle("No Changes");
                            noChangeAlert.setHeaderText(null);
                            noChangeAlert.setContentText("You did not make any changes!");
                            noChangeAlert.showAndWait();
                        } else if ("NOT_FOUND".equals(updateResult)) {
                            emptyIsbn.setText("Book Not Found");
                            emptyIsbn.setTextFill(Color.RED);
                        }
                    } else if (result.isPresent() && result.get() == noButton) {
                        Alert failAlert = new Alert(Alert.AlertType.INFORMATION);
                        failAlert.setTitle("Update Not Successful");
                        failAlert.setHeaderText(null);
                        failAlert.setContentText("The CD was not updated.");
                        failAlert.showAndWait();
                    }

                    setEditPaneDefult();
                } else {
                    emptyIsbn.setText("CD Not Found");
                    emptyIsbn.setTextFill(Color.RED);
                }
            }


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Hides all edit/update panes in the admin interface.
     * <p>
     * Specifically hides:
     * <ul>
     *   <li>CD edit pane ({@link #udePaneCD})</li>
     *   <li>Update/Delete button pane ({@link #uedBtnsPane})</li>
     *   <li>Book edit pane ({@link #udePaneBook})</li>
     * </ul>
     * </p>
     * <p>
     * This method is used internally to reset the UI before displaying new content.
     * </p>
     */
    private void hidePane() {
        udePaneCD.setVisible(false);
        uedBtnsPane.setVisible(false);
        udePaneBook.setVisible(false);
    }

    /**
     * Updates the label showing the total number of books in the library.
     *
     * @param size the total number of books
     */
    @FXML
    public void setLabelNumBookCd(int size) {
        labelTotaleBook.setText(size + "");
    }

    /**
     * Updates the label showing the total number of users in the system.
     *
     * @param size the total number of users
     */
    @FXML
    public void setLabelNumOfUser(int size) {
        numOfUserLabel.setText(size + "");
    }

    /**
     * Displays the dashboard pane and hides other UI sections.
     * <p>
     * This method also refreshes the book table view by calling {@link #setTableViewBooks()}.
     * </p>
     *
     * @param event the mouse event triggered when the user selects the dashboard
     * @throws IOException reserved for future use if FXML or resource loading fails
     */
    @FXML
    public void setDashboardPane(MouseEvent event) throws IOException {
        labelMsg.setText("Welcome To Dashboard");
        resetAdminPage();
        dashboardPane.setVisible(true);
        setTableViewBooks();
    }


    /**
     * Displays all currently borrowed books in the table view.
     * <p>
     * Retrieves the list of borrowed books from {@link AdminService},
     * wraps them in an {@link ObservableList}, and sets it to {@link #tableViewBooks}.
     * </p>
     *
     * @param event the mouse event triggered when the user requests to view borrowed items
     * @throws IOException reserved for future use in case of FXML or file operations
     */
    @FXML
    public void displayItemBorrowed(MouseEvent event) throws IOException {
        ObservableList<Item> observableItem =
                FXCollections.observableArrayList(adminService.getBorrowedItems());
        tableViewBooks.setItems(observableItem);//**
    }

    public void setNumberOfItems() {
        labelTotaleBook.setText("Books :" + adminService.getAllItems().stream()
                .filter(item -> item instanceof Book)
                .count());
        labelTotaleCD.setText("CDs :" + adminService.getAllItems().stream().filter(item -> item instanceof CD).count());
        labelNumOfBorrowItem.setText(adminService.getNumberOfBorrowedItems());
    }

    public void resetAdminPage(){
        formAddItem.setVisible(false);
        editItemPane.setVisible(false);
        dashboardPane.setVisible(false);
        displayUsersPane.setVisible(false);

    }

    @FXML
    public void displayUsers(MouseEvent event) {
        labelMsg.setText("Unregistered Users");
        resetAdminPage();
        List<User>users = adminService.getUsers();
        ObservableList<User> observableUsers = FXCollections.observableArrayList(users);
        tableViewUsers.setItems(observableUsers);
        displayUsersPane.setVisible(true);
    }





}
