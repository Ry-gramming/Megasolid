package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.Transaction;

/**
 * This interface is used to define the methods that the transaction log service must implement.
 */
public interface ITransactionLogService {
    boolean logTransaction(Transaction transaction);
}
