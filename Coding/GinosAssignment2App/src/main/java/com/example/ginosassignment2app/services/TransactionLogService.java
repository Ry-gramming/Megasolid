package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;
import com.example.ginosassignment2app.utils.JSONReader;
import com.example.ginosassignment2app.utils.JSONWriter;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**...
 * Class handles all transaction log operations
 *
 */
public class TransactionLogService implements ITransactionLogService {
    ///  This class will contain logic for Transaction logging
    /// Class will be used by the TransactionLogService

    /// Ryan
    ///

    private final IFileWriter fileWriter;
    private final IFileReader fileReader;

    /// SET The file to be used for logging (This could be changed if another file was used)
    final File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/TransactionLog.JSON");


    /**...
     * TransctionLog Service Constructor
     * @param fileReader - Takes a IFileReader object defined in the service container
     * @param fileWriter - Takes a IFileWriter object defined in the service container
     */
    public TransactionLogService(IFileReader fileReader, IFileWriter fileWriter) {
        this.fileReader = fileReader;
        this.fileWriter = fileWriter;
    }

    /**...
     * This public method is used to log a new transaction to the log JSON File
     * @param transaction - THE Transaction To Be Added To The Log
     * @return A message to indicate a success or failure
     */
    public String logTransaction(Transaction transaction) {
        try {
            List<Transaction> transactions;
            transactions = generateTransactionList();
            transactions.add(transaction);

            fileWriter.writeValueToJSON(transactions, file);
            return "TransactionLog Successfully Created";
        }catch (IOException e){
            return "Unable to Log Transaction";
        }
    }

    /**...
     * This is a private method to generate a List of transaction objects using the existing transactison log.
     * @return A list of transactions currently stored in the JSON
     */
    public List<Transaction> generateTransactionList() throws NullPointerException{

        try {
            List<Transaction> transactions;

            /// Converts the
            transactions = fileReader.convertCurrentFile(Transaction.class, file);

            ///Sorts the transaction list using the compareTo function within the transaction class
            Collections.sort(transactions);
            return transactions;
        }catch (IOException e){
            return null;
        }
    }



}
