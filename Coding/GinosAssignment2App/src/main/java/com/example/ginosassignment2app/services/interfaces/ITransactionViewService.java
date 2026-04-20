package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.Transaction;
import javafx.collections.ObservableList;

import java.util.List;

/**
 * This interface is used to define the methods that the transaction view service must implement.
 */
public interface ITransactionViewService {
    /**
     * This method formats a transaction into a list of strings.
     * @param transaction - The transaction to be formatted.
     * @return List<String> - The formatted transaction.
     */
    public List<String> getFormattedTransaction(Transaction transaction);

    /**
     * This method returns the list of transactions.
     * @return ObservableList<Transaction> - The list of transactions. Allows Events to be listened to.
     */
    ObservableList<Transaction> getTransactions();
}
