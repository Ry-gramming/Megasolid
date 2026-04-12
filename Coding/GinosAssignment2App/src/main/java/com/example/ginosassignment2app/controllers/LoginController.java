package com.example.ginosassignment2app.controllers;


import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.services.interfaces.IAuthenticationService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;

/**
 * This class handles all interactions between the user and LoginView to services (buisness logic).
 */
public class LoginController

{
    private final IAuthenticationService authenticationService;
    private final ISessionManager sessionManager;
    private final SceneManager sceneManager = App.getSceneManager();

    /**
     * write in here what is happening here
     * @param pAuthenticationService
     * @param pSessionManager
     */
    public LoginController(IAuthenticationService pAuthenticationService, ISessionManager pSessionManager) {
        /// CALLUM - comments and error checking
        authenticationService = pAuthenticationService;
        sessionManager = pSessionManager;
    }

    @FXML
    private TextField usernameInput;

    @FXML
    private PasswordField passwordInput;

    @FXML
    private Label errorLabel;

    @FXML
    private Button loginBtn;

    @FXML
    private void login(ActionEvent event){

        String username = usernameInput.getText();
        String password = passwordInput.getText();



        ///Check that on Login all the fields are filled before continuing
        if(username.isEmpty() || password.isEmpty()){
            errorLabel.setText("Please fill in all fields");
            return;
        }
        if(username.isEmpty()){
            errorLabel.setText("Please enter a username");
            return;
        }
        if(password.isEmpty()){
            errorLabel.setText("Please enter a password");
            return;
        }
        boolean success = authenticationService.login(usernameInput.getText(), passwordInput.getText());

        if (!success) {
            errorLabel.setText("Invalid username or password");
            return;
        }

        IUser user = sessionManager.getCurrentUser();

        if (user == null) {
            errorLabel.setText("System error: User session not found");
            return;
        }

        if (user.getAccessLevel() == AccessLevel.CUSTOMER){
            try {
                sceneManager.changeScene(GlobalValues.CUSTOMER_HOME_FXML);
            }catch (Exception e){
                e.printStackTrace();
            }
        }

        if (user.getAccessLevel() == AccessLevel.ADMIN){
            try {
                System.out.println(GlobalValues.ADMIN_HOME_FXML);
                sceneManager.changeScene(GlobalValues.ADMIN_HOME_FXML);
            }catch (IOException e){
                e.printStackTrace();
            }
        }
    }
}
