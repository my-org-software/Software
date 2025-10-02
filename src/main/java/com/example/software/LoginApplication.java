package com.example.software;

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

    private  ArrayList<Admin> admins = new ArrayList<Admin>(10);
    private  ArrayList<User> Users = new ArrayList<User>(10);

    private Admin findAdmin;
    public void initialize(){
        Admin admin1 = new Admin("admin","admin","123");
        Admin mo = new Admin("Khatib","mo","123");
        Admin malek = new Admin("Malek Sos","malek","123");
        Admin yazeed = new Admin("YZ Omar","yazeed","123");
        User ahmad = new User("ahmad", "123");
        admins.add(admin1);
        admins.add(mo);
        admins.add(malek);
        admins.add(yazeed);
        Users.add(ahmad);
    }




    @FXML
    private void onClickLogin(MouseEvent event) throws IOException {
        String username = userName.getText();
        String password = passward.getText();
        User user=new User(username, password);
        if(userName.getText().equals("") || passward.getText().equals("")) {
            errorLabel.setText("Please fill all the fields");
        }else if (checkAdmin()){
            //SessionManager.setCurrentUser(user);
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("admin-page.fxml"));
                Parent root = loader.load();
                AdminController controller = loader.getController();

                controller.setCurrentAdmin(findAdmin);


                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene scene = new Scene(root);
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

    boolean checkAdmin() {
        String username = userName.getText().trim();
        String password = passward.getText();

        for (Admin a : admins) {
            if (a.getUserName().equals(username) && a.getPassword().equals(password)) {
                findAdmin = a;
                return true;
            }
        }
        return false;
    }
}
