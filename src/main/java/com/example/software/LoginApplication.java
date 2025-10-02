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

    private static final HashMap<String, String> users = new HashMap<>();
    private ArrayList<User> usersList = new ArrayList<>(10);
    private  ArrayList<Admin> admin = new ArrayList<Admin>(10);
    private Admin findAdmin;
    public void initialize(){
        Admin admin1 = new Admin("admin","admin","123");
        Admin mo = new Admin("Khatib","mo","123");
        Admin malek = new Admin("Malek Sos","malek","123");
        Admin yazeed = new Admin("YZ Omar","yazeed","123");
        admin.add(admin1);
        admin.add(mo);
        admin.add(malek);
        admin.add(yazeed);

        User user1=new User("user","123");
        usersList.add(user1);
    }
    static {
        users.put("mo", "1234");
        users.put("ahmad", "1111");
        users.put("han", "2222");
        users.put("jamal", "3333");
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

        } else if (username.equals("user")&&password.equals("123")) {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("user-page.fxml"));
            Parent root = loader.load();
            UserController controller = loader.getController();
            controller.setCurrentUser(user);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            String css=this.getClass().getResource("application.css").toExternalForm();
            String css1 = this.getClass().getResource("login.css").toExternalForm();
            String css2 = this.getClass().getResource("style.css").toExternalForm();
            scene.getStylesheets().addAll(css,css1,css2);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();

        } else {
            errorLabel.setText("Username or password is incorrect");
        }
    }

    boolean checkAdmin() {
        String username = userName.getText().trim();
        String password = passward.getText();

        for (Admin a : admin) {
            if (a.getUserName().equals(username) && a.getPassword().equals(password)) {
                findAdmin = a;
                return true;
            }
        }
        return false;
    }
}
