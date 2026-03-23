package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.services.AccountCreationService;
import com.example.ginosassignment2app.services.interfaces.IAccountCreationService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class AccountCreationController {
    private final IAccountCreationService accountCreationService;

    public AccountCreationController(ServiceContainer serviceContainer) {
        accountCreationService = serviceContainer.getAccountCreationService();
    }

    @FXML
    private TextField usernameInput;

    @FXML
    private PasswordField passwordInput;

    @FXML
    private PasswordField passwordCompare;
    /// CALLUM AND KORBEN

    @FXML
    private void register(ActionEvent actionEvent){
        String username = usernameInput.getText();
        if (passwordInput.getText().equals(passwordCompare.getText())){

            String result = accountCreationService.createAccount(username, passwordInput.getText());
            System.out.println(result);
        }
        else {
            System.out.println("Invalid Password");
        }


    }

    //HANDLES UPDATING AND DISPLAYING ACCOUNT CREATION VIEW
    //This class will be used to send the userinput to the IAccountCreationService Later


}
