package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

import java.io.*;
import java.time.LocalDateTime;
import java.util.List;

public class CustomerHomeController  {

    private ISessionManager sessionManager;
    public CustomerHomeController(ServiceContainer serviceContainer, ISessionManager pSessionManager) {
        /// GROUP EFFORT
        this.sessionManager = pSessionManager;

    }
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    private void goToAccountView(ActionEvent actionEvent){
        App.changeScene("/com/example/ginosassignment2app/FXML/accountManagementView.fxml");
    }
    @FXML
    private void goToMenuView(ActionEvent actionEvent){
        App.changeScene("/com/example/ginosassignment2app/FXML/productMenu.fxml");
    }




//    ///TESTING ONLY///
//    public static void main(String[] args) {
//        LocalDateTime currentDateTime = LocalDateTime.now();
//
//        CustomerHomeController test = new CustomerHomeController(new ServiceContainer());
//
//        Transaction testTransaction = new Transaction("123451", currentDateTime.toString());
//
//        ServiceContainer testServiceContainer = new ServiceContainer();
//
//        ITransactionLogService logService = testServiceContainer.getTransactionLogService();
//
//        System.out.println(logService.logTransaction(testTransaction));
//
//        testTransaction = null;
//    }
}
