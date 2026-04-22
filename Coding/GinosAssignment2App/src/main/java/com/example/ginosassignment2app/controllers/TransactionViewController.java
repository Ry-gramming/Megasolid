package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionViewService;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;


import java.util.List;
import java.util.Observable;

/**
 * This class handles all interactions between the user and TransactionView to services (business logic).
 *
 */
public class TransactionViewController {

    /**
     * The ITransactionViewService object from the service container
     */
    private final ITransactionViewService transactionViewService;

    /**
     * The ISessionManager object from the service container
     */
    private final ISessionManager sessionManager;

    /**
     * Constructor for TransactionViewController - sets the session manager and transaction view service
     * @param sessionManager The session manager object from the service container
     * @param transactionViewService The transaction view service object from the service container
     */
    public  TransactionViewController(ISessionManager sessionManager, ITransactionViewService transactionViewService)
    {
        this.sessionManager = sessionManager;
        this.transactionViewService = transactionViewService;
    }

    /**
     * The transaction list view - displays all transactions
     */
    @FXML
    private ListView<Transaction> transactionList;

    /**
     * The products list view - displays all products in a selected transaction
     */
    @FXML
    private ListView<String> productsList;


    /**
     * Initializes the transaction viewer
     * Retrieves all transactions and displays them on a scroll pane within text flows.
     */
    @FXML
    protected void initialize(){

        /// IF THE USER IS NOT LOGGED IN OR SHOULD NOT ACCESS THE VIEW
        IUser currentUser = sessionManager.getCurrentUser();
        if(currentUser == null || currentUser.getAccessLevel() != AccessLevel.ADMIN){
            /// Hide All Lists
            transactionList.setDisable(true);
            productsList.setDisable(true);

           /// Alert the user that they do not have permission to view this page
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("You do not have permission to view this page");

            /// If the user is logged in, redirect them to the home page
        /// If the user is not logged in, exit the application
            alert.setOnCloseRequest(event -> {
                if(currentUser == null){
                    App.getSceneManager().changeScene(GlobalValues.WELCOME_FXML);
                    return;
                }
                if(currentUser.getAccessLevel() == AccessLevel.CUSTOMER){
                    App.getSceneManager().changeScene(GlobalValues.CUSTOMER_HOME_FXML);
                }
            });
            alert.showAndWait();

            return;
        }

        /// IF THE USER IS LOGGED IN AND SHOULD ACCESS THE VIEW
        /// Adds event listener to transactionlist when transaction is selected
        /// Run the show transaction details method
        transactionList.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> showTransactionDetails(newValue));
        /// Set the items of the transaction list to the transactions from the transaction view service
        ObservableList<Transaction> transactions = transactionViewService.getTransactions();


        if(transactions == null || transactions.isEmpty()){
            alertAndChange("No Transactions Found");
            return;
        }
        transactionList.setItems(transactions);


    }

    /**
     * Displays the details of a selected transaction
     * Clears the products list and adds the formatted transaction to the list
     * @param transaction The transaction to display - retrieved from the transaction list
     */
    private void showTransactionDetails(Transaction transaction){
        productsList.getItems().clear();
       List<String> productList = transactionViewService.getFormattedTransaction(transaction);
       if(productList == null && transaction != null){
           alertAndChange("no Products Found for Transaction");
           return;
       }
       if(productList == null){
           return;
       }
       productsList.getItems().addAll(productList);
    }

    /**
     * Alerts the user of an error and returns to the previous scene
     * @param message The message to display in the alert
     */
    private void alertAndChange(String message){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(message);
        alert.showAndWait();
        App.getSceneManager().returnToPreviousScene();
    }
}
