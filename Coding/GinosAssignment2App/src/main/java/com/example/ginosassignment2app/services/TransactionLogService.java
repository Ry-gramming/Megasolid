package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.JSONReader;
import com.example.ginosassignment2app.JSONWriter;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionLogService implements ITransactionLogService {
    ///  This class will contain logic for Transaction logging
    /// Class will be used by the TransactionLogService

    /// Ryan
    ///

    File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/TransactionLog.JSON");
    private ObjectMapper mapper;
    public TransactionLogService(ObjectMapper mapper) {
        this.mapper = mapper;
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

            JSONWriter writer = new JSONWriter();
            writer.writeValueToJSON(transactions, file);
            return "TransactionLog Successfully Created";

        }catch (Exception e){
            return "TransactionLog Failed";
        }



    }

    /**...
     * This is a private method to generate a List of transaction objects using the existing transactiZon log.
     * @return A list of transactions currently stored in the JSON
     */
    private List<Transaction> generateTransactionList() {
        JSONReader reader = new  JSONReader();
        List<Transaction> transactions = new ArrayList<>();
        Transaction transaction = new Transaction();
        transactions.add(transaction);

        transactions = reader.convertCurrentFile(Transaction.class,file);

        return transactions;
    }



}
