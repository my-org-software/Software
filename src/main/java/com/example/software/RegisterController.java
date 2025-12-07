package com.example.software;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

public class RegisterController {
    private final AuthService authService = new AuthService();

    @FXML
    private TextField fullNameField;
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private TextField emailField;
    @FXML
    private Label infoLabel;

    @FXML
    void onRegister(MouseEvent event) {
        if(fullNameField.getText().isEmpty()||usernameField.getText().isEmpty()||passwordField.getText().isEmpty()||emailField.getText().isEmpty()){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Incomplete Information");
            alert.setHeaderText("Some fields are missing.");
            alert.setContentText("Please fill in all required fields before continuing.");
            alert.showAndWait();
            infoLabel.setText("PLZ fill all argument");

        }else{
            boolean ok = authService.register(
                    fullNameField.getText(),
                    usernameField.getText(),
                    passwordField.getText(),
                    emailField.getText()
            );
            if (ok) {
                infoLabel.setText("Registration successful. Please login.");
            } else {
                infoLabel.setText("Registration failed. Username may already exist or invalid data.");
            }
        }

    }

    @FXML
    public void onClickLogin(MouseEvent event) throws IOException {
        try {
            FXMLLoader loader= new FXMLLoader(getClass().getResource("login-page3.fxml"));
            Parent root=loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            String css1 = this.getClass().getResource("application.css").toExternalForm();
            String css2 = this.getClass().getResource("login.css").toExternalForm();
            String css3 = this.getClass().getResource("style.css").toExternalForm();
            scene.getStylesheets().addAll(css1, css2, css3);
            stage.setResizable(false);
            stage.setScene(scene);
            stage.show();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
