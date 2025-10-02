package com.example.software;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;

public class AdminController {
    @FXML
    private Label labelName;
    @FXML
    private Button logOutAdmin;

    private Admin admin;

    public void setCurrentAdmin(Admin admin){

        this.admin = admin;
        if (labelName != null && admin != null) {
            labelName.setText("Welcome, " + admin.getFullName());
        }
    }


    public void logOut(MouseEvent event) throws IOException {
        SessionManager.clear();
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
            System.out.println("*****************************************************");
            /*fknpajg jwreg -jg w-r9 g-w9g j-9rg*/
            e.printStackTrace();
        }
    }


}
