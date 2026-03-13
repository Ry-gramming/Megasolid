package com.example.ginosassignment2app.models;

import java.time.LocalDateTime;
import java.util.List;

public class Transaction {
    /// Holds - CustomerID, TransactionTime, Items Purchased, Cost Of Purchase

    private String customerID;
    private String transactionTime;
    private List<Product> products;
    private int costGBP;

    public Transaction(){

    }

    public Transaction(String pCustomerID, String transactionTime) {
        customerID = pCustomerID;
        this.transactionTime = transactionTime;

    }

    public String getCustomerID() {
        return customerID;
    }
    public String getTransactionTime() {
        return transactionTime;
    }
}
