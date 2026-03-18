package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.util.List;

public class TransactionViewController {


    private final ServiceContainer serviceContainer;

    public  TransactionViewController(ServiceContainer serviceContainer) {
        this.serviceContainer = serviceContainer;
    }


    @FXML
    private VBox transactionList;


    @FXML
    protected void initialize(){
        ITransactionLogService transactionLogService = serviceContainer.getTransactionLogService();

        List<Transaction> transactions = transactionLogService.generateTransactionList();

        for (Transaction transaction : transactions){
            TextFlow flow = new TextFlow();

            Text date = new Text(transaction.getTransactionTime().toString() + " ");

            Text customer = new Text("Customer: " + transaction.getCustomerID() + " ");

            flow.getChildren().addAll(date, customer);

            transactionList.getChildren().add(flow);
        }

/// https://stackoverflow.com/questions/5927109/sort-objects-in-arraylist-by-date

    }



}
