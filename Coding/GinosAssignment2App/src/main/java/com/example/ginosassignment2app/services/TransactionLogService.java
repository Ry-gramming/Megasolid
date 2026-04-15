package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.example.ginosassignment2app.utils.TransactionRepository;

import java.io.*;

/**
 * Class handles all transaction log operations
 *
 */
public class TransactionLogService implements ITransactionLogService {
    ///  This class will contain logic for Transaction logging
    /// Class will be used by the TransactionLogService

    /// Ryan
    ///

    private final TransactionRepository transactionRepository;

    /// SET The file to be used for logging (This could be changed if another file was used)
    final File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Transactions.JSON");


    public TransactionLogService(TransactionRepository pTransactionRepository) {
        this.transactionRepository = pTransactionRepository;
    }

    /**
     * This public method is used to log a new transaction to the log JSON File
     *
     * @param transaction - THE Transaction To Be Added To The Log
     * @return
     */
    public String logTransaction(Transaction transaction) {
        try {
            transactionRepository.addTransaction(transaction);
        } catch (Exception e) {
        }
        return null;
    }
}
