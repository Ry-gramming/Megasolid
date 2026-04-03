package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.Transaction;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

/**...
 * This interface is used to define the methods that the transaction log service must implement.
 */
public interface ITransactionLogService {
    String logTransaction(Transaction transaction);
    List<Transaction> generateTransactionList() throws NullPointerException;

}
