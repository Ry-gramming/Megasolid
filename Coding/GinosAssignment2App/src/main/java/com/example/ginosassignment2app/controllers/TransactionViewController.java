package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.TransactionViewService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.example.ginosassignment2app.services.interfaces.ITransactionViewService;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;

import java.util.ArrayList;
import java.util.List;

/**
 * This class handles all interactions between the user and TransactionView to services (buisness logic).
 *
 */
public class TransactionViewController {

    private final ITransactionLogService transactionLogService;
    private final ISessionManager sessionManager;
    private final ITransactionViewService transactionViewService;


    /**
     * This constructor retrieves the services from the service container and assigns them to the controller variables.
     * @param pTransactionLogService - The ITransactionLogService object from the service container
     * @param pSessionManager - The ISessionManager object from the service container
     */
    public  TransactionViewController(ITransactionLogService pTransactionLogService, ISessionManager pSessionManager, ITransactionViewService transactionViewService)
    {
        this.transactionLogService = pTransactionLogService;
        this.sessionManager = pSessionManager;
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
        transactionList.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> showTransactionDetails(newValue));
        try {

            List<Transaction> transactions = transactionLogService.generateTransactionList();

            transactionList.getItems().addAll(transactions);

        }catch (NullPointerException e){
            System.out.println("Unable to access Log File");
        }
/// https://stackoverflow.com/questions/5927109/sort-objects-in-arraylist-by-date
    }

    private void showTransactionDetails(Transaction transaction){
        productsList.getItems().clear();
       List<String> productList = transactionViewService.getFormattedTransaction(transaction);

       productsList.getItems().addAll(productList);
    }





}
