package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionViewService;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;

import java.io.IOException;
import java.util.List;

/**
 * This class handles all interactions between the user and TransactionView to services (buisness logic).
 *
 */
public class TransactionViewController {


    private final ITransactionViewService transactionViewService;

    private final ISessionManager sessionManager;

    /**
     * This constructor retrieves the services from the service container and assigns them to the controller variables.
     * @param pTransactionLogService - The ITransactionLogService object from the service container
     * @param pSessionManager - The ISessionManager object from the service container
     */
    public  TransactionViewController(ISessionManager sessionManager, ITransactionViewService transactionViewService)
    {
        this.sessionManager = sessionManager;
        this.transactionViewService = transactionViewService;
    }

    @FXML
    private ListView<Transaction> transactionList;
    @FXML
    private ListView<String> productsList;


    /**
     * Initializes the transaction viewer
     * Retrieves all transactions and displays them on a scroll pane within text flows.
     */
    @FXML
    protected void initialize(){

        if(sessionManager.getCurrentUser() == null || sessionManager.getCurrentUser().getAccessLevel() != AccessLevel.ADMIN){
            transactionList.setDisable(true);
            productsList.setDisable(true);
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("You do not have permission to view this page");

            alert.setOnCloseRequest(event -> {
                if(sessionManager.getCurrentUser() == null){
                    System.exit(0);
                }
                if(sessionManager.getCurrentUser().getAccessLevel() == AccessLevel.CUSTOMER){
                    try {
                        App.getSceneManager().changeScene(GlobalValues.CUSTOMER_HOME_FXML);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            });
            alert.showAndWait();

            return;
        }

        transactionList.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> showTransactionDetails(newValue));

        transactionList.setItems(transactionViewService.getTransactions());
/// https://stackoverflow.com/questions/5927109/sort-objects-in-arraylist-by-date
    }

    private void showTransactionDetails(Transaction transaction){
        productsList.getItems().clear();
       List<String> productList = transactionViewService.getFormattedTransaction(transaction);
       productsList.getItems().addAll(productList);

    }

}
