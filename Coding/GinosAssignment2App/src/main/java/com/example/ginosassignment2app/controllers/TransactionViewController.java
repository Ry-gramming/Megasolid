package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.util.List;

/**
 * This class handles all interactions between the user and TransactionView to services (buisness logic).
 *
 */
public class TransactionViewController {

    private final ITransactionLogService transactionLogService;
    private final ISessionManager sessionManager;

    /**
     * This constructor retrieves the services from the service container and assigns them to the controller variables.
     * @param pTransactionLogService - The ITransactionLogService object from the service container
     * @param pSessionManager - The ISessionManager object from the service container
     */
    public  TransactionViewController(ITransactionLogService pTransactionLogService, ISessionManager pSessionManager)
    {
        this.transactionLogService = pTransactionLogService;
        this.sessionManager = pSessionManager;
    }


    @FXML
    private VBox transactionList;


    /**
     * Initializes the transaction viewer
     * Retrieves all transactions and displays them on a scroll pane within text flows.
     */
    @FXML
    protected void initialize(){
        try {


            List<Transaction> transactions = transactionLogService.generateTransactionList();

            for (Transaction transaction : transactions) {
                TextFlow flow = new TextFlow();

                Text date = new Text(transaction.getTransactionTime().toString() +"\n");

                Text customer = new Text("Customer: " + transaction.getCustomerID() + "\n ");

                Text cost = new Text("Cost: " + transaction.getCostGBP() +"\n");

                Text products = new Text("Products: \n ");
                for(CartItem item : transaction.getProducts()){
                    products.setText(products.getText() + item + "\n");
                }

                flow.getChildren().addAll(date, customer, cost, products);

                transactionList.getChildren().add(flow);
            }
        }catch (NullPointerException e){
            System.out.println("Unable to access Log File");
        }
/// https://stackoverflow.com/questions/5927109/sort-objects-in-arraylist-by-date

    }



}
