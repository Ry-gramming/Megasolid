package com.example.ginosassignment2app.controllers;


import com.example.ginosassignment2app.ServiceContainer;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController

{
    public LoginController(ServiceContainer serviceContainer) {
        /// CALLUM
    }

    @FXML
    private TextField usernameInput;

    @FXML
    private PasswordField passwordInput;

    @FXML
    private Button loginButton;

    @FXML
    private void login(ActionEvent event){
        System.out.println(usernameInput.getText());
        usernameInput.clear();
        System.out.println(passwordInput.getText());
        passwordInput.clear();
    }
}
