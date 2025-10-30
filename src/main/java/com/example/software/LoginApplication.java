package com.example.software;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class LoginApplication  {
    @FXML
    private Button login;



    @FXML
    private PasswordField passward;

    @FXML
    private Button signUp;

    @FXML
    private TextField userName;

    @FXML
    private Label errorLabel;

    private List<Person> PersonList = new ArrayList<Person>();
    public static List<Book> bookList = new  ArrayList<Book>();
    public List<Loan> loans=new ArrayList<>();
    public ObservableList<Loan> observableLoans= FXCollections.observableArrayList();
    private Admin LoggedAdmin = null;
    private User Loggeduser = null;
    public void initialize(){
        Admin admin1 = new Admin("admin","admin","123", Type.admin);
        Admin mo = new Admin("Khatib","mo","123", Type.admin);
        Admin malek = new Admin("Malek Sous","malek","123",  Type.admin);
        Admin yazeed = new Admin("YZ Omar","yazeed","123",  Type.admin);
        PersonList.add(admin1);
        PersonList.add(mo);
        PersonList.add(malek);
        PersonList.add(yazeed);
        User user1 = new User("user1", "user1", "123", Type.user);
        User user2 = new User("user2", "user2", "123", Type.user);
        User user3 = new User("user3", "user3", "123", Type.user);
        PersonList.add(user1);
        PersonList.add(user2);
        PersonList.add(user3);



        long count1=PersonList.stream()
                .filter(p -> p.getType() == Type.user)
                .count();
        System.out.println("--------------------------\n"+count1+"--------------------------\n");
    }
    @FXML
    private void onClickLogin(MouseEvent event) throws IOException {
        String username = userName.getText();
        String password = passward.getText();
        if(userName.getText().equals("") || passward.getText().equals("")) {
            errorLabel.setText("Please fill all the fields");
        }else if (checkPerson() != null) {
            FXMLLoader loader;
            Parent root;
            try {//
                if(checkPerson().getType().equals(Type.admin)) {
                     loader = new FXMLLoader(getClass().getResource("admin-page.fxml"));
                     root = loader.load();
                    Admin controller = loader.getController();
                    LoggedAdmin = (Admin) checkPerson();
                    controller.setCurrentAdmin(LoggedAdmin);
                    controller.setBookList((ArrayList<Book>) bookList);
                    controller.SetTableViewBooks();
                    controller.setLabelNumBookCd(bookList.size());
                    controller.setLabelNumOfUser((int) PersonList.stream()
                            .filter(p -> p.getType() == Type.user)
                            .count());
                } else{
                    loader = new FXMLLoader(getClass().getResource("user-page.fxml"));
                    root = loader.load();
                    User controller = loader.getController();
                    Loggeduser = (User) checkPerson();
                    controller.setCurrentUser(Loggeduser);
                    controller.setBookList((ArrayList<Book>) bookList);
                    controller.setLibraryTableView();
                    controller.setLoans((ObservableList<Loan>) observableLoans);

                }

                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene scene = new Scene(root);
                stage.setResizable(false);
                String css=this.getClass().getResource("application.css").toExternalForm();
                String css1 = this.getClass().getResource("login.css").toExternalForm();
                String css2 = this.getClass().getResource("style.css").toExternalForm();
                scene.getStylesheets().addAll(css,css1,css2);
                stage.setResizable(false);
                stage.setScene(scene);
                stage.show();

            }catch (IOException e) {
                e.printStackTrace();
            }

        }
        else {
            errorLabel.setText("Username or password is incorrect");
        }
    }

    Person checkPerson() {
        //check person
        for (Person person : PersonList) {
            if(person.getUserName().equals(userName.getText())){
                if(person.getPassword().equals(passward.getText())){
                    return person;
                }
            }
        }
        return null;
    }
}
