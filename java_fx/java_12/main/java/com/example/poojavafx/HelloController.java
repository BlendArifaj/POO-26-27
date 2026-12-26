package com.example.poojavafx;

import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

public class HelloController {
    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private void handleSubmit(){
        String firstName = this.firstNameField.getText();
        String lastName = this.lastNameField.getText();
        String email = this.emailField.getText();
        String password = this.passwordField.getText();
        CreateUser user = new CreateUser(firstName, lastName, email, password);
        try{
            ControllerAction.saveObject(user);
        }catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        }
    }

    @FXML
    private void handleCancel(){

    }

}