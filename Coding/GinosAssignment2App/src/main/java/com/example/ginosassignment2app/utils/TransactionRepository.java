package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Transaction;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TransactionRepository implements IRepository<Transaction>, IWritableRepo<Transaction>{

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
            if(transactions == null){
                transactions = new ArrayList<>();
            }
            Collections.sort(transactions);
        }catch (IOException e){
            throw new RuntimeException("Unable to read transactions from file",e);
        }
    }

    @Override
    public List<Transaction> getAll(){
        try {
            populateTransactions();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
        return transactions;
    }

    @Override
    public void clearMemory(){
        transactions = null;
    }

    @Override
    public void add(Transaction transaction){

        populateTransactions();
        transactions.add(transaction);
        Collections.sort(transactions);
        saveTransactions();
    }

    private void saveTransactions(){
        try{
            fileWriter.writeValueToJSON(transactions, file);
            transactions = null;
        } catch (IOException e) {
            throw new RuntimeException("Unable to write transactions to file",e);
        }
    }

}

