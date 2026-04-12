package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.example.ginosassignment2app.utils.TransactionRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.*;
import java.util.Collections;
import java.util.List;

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
     * @param transaction - THE Transaction To Be Added To The Log
     * @return A message to indicate a success or failure
     */
    public String logTransaction(Transaction transaction) {
        try {
            transactionRepository.addTransaction(transaction);
            return "TransactionLog Successfully Created";
        } catch (Exception e) {
            return "TransactionLog Failed To Be Created";
        }
    }

    /**
     * This is a private method to generate a List of transaction objects using the existing transactison log.
     * @return A list of transactions currently stored in the JSON
     */
    public List<Transaction> generateTransactionList(){

        return transactionRepository.getTransactions();

    }
}
