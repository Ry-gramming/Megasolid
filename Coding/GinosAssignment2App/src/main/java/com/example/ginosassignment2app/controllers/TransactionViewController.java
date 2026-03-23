package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.util.List;

/**...
 * This class handles all interactions between the user and system while in TransactionView
 */
public class TransactionViewController {

    private final ServiceContainer serviceContainer;


    public  TransactionViewController(ServiceContainer serviceContainer) {
        this.serviceContainer = serviceContainer;
    }


    @FXML
    private VBox transactionList;


    /**...
     * Initializes the transaction viewer
     * Retrieves all transactions and displays them on a scroll pane within text flows.
     */
    @FXML
    protected void initialize(){
        try {
            ITransactionLogService transactionLogService = serviceContainer.getTransactionLogService();

            List<Transaction> transactions = transactionLogService.generateTransactionList();

            for (Transaction transaction : transactions) {
                TextFlow flow = new TextFlow();

                Text date = new Text(transaction.getTransactionTime().toString() + " ");

                Text customer = new Text("Customer: " + transaction.getCustomerID() + " ");

                flow.getChildren().addAll(date, customer);

                transactionList.getChildren().add(flow);
            }
        }catch (NullPointerException e){
            System.out.println("Unable to access Log File");
        }
/// https://stackoverflow.com/questions/5927109/sort-objects-in-arraylist-by-date

    }



}
