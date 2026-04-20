package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.Transaction;

import java.util.List;

/**
 * This interface is used to define the methods that the transaction log service must implement.
 */
public interface ITransactionLogService {
    /**
     * This method logs a transaction to the transaction log.
     * @param transaction - The transaction to be logged.
     * @return boolean - True if the transaction was logged successfully, false otherwise.
     */
    boolean logTransaction(String customerName, List<CartItem> items, double totalCost);
}
