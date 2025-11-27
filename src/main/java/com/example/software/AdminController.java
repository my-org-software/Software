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
import java.util.Optional;

public class AdminController {
    private Repository repo = Repository.getInstance();// df;lsdfk;sdlfk;lsdfk;sdlf

    private AdminService adminService = new AdminService();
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
    private Label InfoTxt_Add;
    @FXML
    private Pane udePaneBook;

    @FXML
    private Pane udePaneCD;

    @FXML
    private Pane uedBtnsPane;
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
    private TableView<Item> tableViewBooks;


    private Book LocatedBook = null;

    public void initialize() {  //set columns of the table view in amin page --> dashboard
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

    public void setCurrentAdmin(Admin admin) {
        this.admin = admin;
        if (admin != null) {
            labelName.setText("Welcome, " + admin.getFullName());
        }
    }

    public void SetTableViewBooks() {
        ObservableList<Item> observableBooks = FXCollections.observableArrayList(adminService.getAllBooks());
        System.out.println("Book List -> " + adminService.getAllBooks().size() + "\n");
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
        } catch (IOException e) {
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
        } else {
            InfoTxt_Add.setTextFill(Color.RED);
            InfoTxt_Add.setText("Invalid data or ISBN exists");
        }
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

    @FXML
    public void editItem(MouseEvent event) throws IOException {
        setEditPaneDefult();
    }

    public void setEditPaneDefult() {
        editItemPane.setVisible(true);
        formAddItem.setVisible(false);
        dashboardPane.setVisible(false);
        emptyIsbn.setText("");
        udePaneBook.setVisible(false);
        uedBtnsPane.setVisible(false);
        udePaneCD.setVisible(false);
        searchTextField.clear();
    }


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
    private void onItemCDSelected(ActionEvent event) throws IOException {
        try {
            hidePane();
            if (searchTextField.getText().equals("")) {
                emptyIsbn.setText("Please Enter CD ID");
                udePaneCD.setVisible(false);
                udePaneBook.setVisible(false);
                uedBtnsPane.setVisible(false);
            } else {
                emptyIsbn.setText("");
                udePaneCD.setVisible(true);
                udePaneBook.setVisible(false);
                uedBtnsPane.setVisible(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void deleteBookBtnClick(MouseEvent event) throws IOException {
        try {
            if (LocatedBook != null) {
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Delete Confirmation");
                alert.setHeaderText("Are you sure you want to delete this book?");
                alert.setContentText("This action cannot be undone.");
                Optional<ButtonType> result = alert.showAndWait();

                if (result.isPresent() && result.get() == ButtonType.OK) {
                    boolean success = adminService.deleteBook(LocatedBook.getTitle());
                    if (success) {
                        setLabelNumBookCd(adminService.getBookCount());
                    }else {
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void updateBookBtnClick(MouseEvent event) throws IOException {
        try {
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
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
    @FXML
    public void setDashboardPane(MouseEvent event) throws IOException {
        dashboardPane.setVisible(true);
        SetTableViewBooks();
        formAddItem.setVisible(false);
        editItemPane.setVisible(false);
    }

    @FXML
    public void displayItemBorrowed(MouseEvent event) throws IOException {
        ObservableList<Item> observableItem =
                FXCollections.observableArrayList(adminService.getBorrowedBooks());
        tableViewBooks.setItems(observableItem);//**
    }

}
