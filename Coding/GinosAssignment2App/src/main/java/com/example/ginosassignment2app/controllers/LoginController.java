package com.example.ginosassignment2app.controllers;


import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.services.interfaces.IAuthenticationService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController

{

    private IAuthenticationService authenticationService;

    public LoginController(ServiceContainer serviceContainer) {
        /// CALLUM
        authenticationService = serviceContainer.getAuthenicationService();
    }

    @FXML
    private TextField usernameInput;

    @FXML
    private PasswordField passwordInput;

    @FXML
    private Button loginButton;

    @FXML
    private void login(ActionEvent event){
        authenticationService.login(usernameInput.getText(), passwordInput.getText());
    }
}
