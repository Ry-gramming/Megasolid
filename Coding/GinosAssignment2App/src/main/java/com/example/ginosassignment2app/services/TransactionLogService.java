package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.example.ginosassignment2app.utils.IWritableRepo;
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

    private final IWritableRepo<Transaction> transactionRepository;

    /**
     * Constructor for TransactionLogService
     * @param pTransactionRepository - The transaction repository object from the service container
     */
    public TransactionLogService(IWritableRepo<Transaction> pTransactionRepository) {
        this.transactionRepository = pTransactionRepository;
    }

    /**
     * This public method is used to log a new transaction to the log JSON File
     * @param transaction - THE Transaction To Be Added To The Log
     * @return boolean - True if the transaction was logged successfully, false otherwise.
     */
    @Override
    public boolean logTransaction(Transaction transaction) {
        try {
            transactionRepository.add(transaction);
            return true;

        } catch (RuntimeException e) {
            return false;
        }

    }
}
