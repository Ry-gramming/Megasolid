package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.models.Transaction;
import javafx.collections.ObservableList;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class TransactionRepository implements IRepository{

    private final IFileReader fileReader;
    private final IFileWriter fileWriter;
    private final File file = new File(GlobalValues.TRANSACTION_JSON);
    private List<Transaction> transactions;

    public TransactionRepository(IFileReader fileReader, IFileWriter fileWriter) {
        this.fileReader = fileReader;
        this.fileWriter = fileWriter;
    }

    private void populateTransactions(){
        try {
            transactions = fileReader.convertCurrentFile(Transaction.class, file);
            Collections.sort(transactions);
        }catch (IOException e){
            e.printStackTrace();
            transactions = List.of();
        }
    }

    public List<Transaction> getTransactions(){
        populateTransactions();
        return transactions;
    }

    @Override
    public void clearMemory(){
        transactions = null;
    }

    public void addTransaction(Transaction transaction){
        populateTransactions();
        transactions.add(transaction);
        saveTransactions();
    }

    private void saveTransactions(){
        try{
            fileWriter.writeValueToJSON(transactions, file);
            transactions = List.of();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}

