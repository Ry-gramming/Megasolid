package com.example.ginosassignment2app.controllers;


import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.SessionManager;
import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.IAuthenticationService;
import com.sun.source.tree.TryTree;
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
        authenticationService = serviceContainer.getAuthenticationService();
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
        try {
            IUser user = SessionManager.INSTANCE.getCurrentUser();
            if (user.getAccessLevel() == AccessLevel.CUSTOMER) {
                App.changeScene("FXML/customerHome.fxml");
            }
            if (user.getAccessLevel() == AccessLevel.ADMIN) {
                App.changeScene("FXML/adminHome.fxml");
            }
        }catch (NullPointerException e){
            System.out.println("no user logged in");
        }
    }
}
