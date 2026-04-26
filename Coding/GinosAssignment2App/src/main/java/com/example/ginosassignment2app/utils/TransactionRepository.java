package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Transaction;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/**
 * This class handles the retrieval of transactions from the JSON file
 * and the saving of transactions to the JSON file
 */
public class TransactionRepository implements IRepository<Transaction>, IWritableRepo<Transaction>{

    /**
     * The file reader object from the service container
     */
    private final IFileReader fileReader;
    /**
     * The file writer object from the service container
     */
    private final IFileWriter fileWriter;
    /**
     * The file object for the transactions JSON file
     */
    private final File file = new File(GlobalValues.TRANSACTION_JSON);
    /**
     * The list of transactions
     */
    private List<Transaction> transactions;

    private IFileWriter txtWriter = new TXTWriter();
    /**
     * Constructor for TransactionRepository
     * @param fileReader - The file reader object from the service container
     * @param fileWriter - The file writer object from the service container
     */
    public TransactionRepository(IFileReader fileReader, IFileWriter fileWriter) {
        this.fileReader = fileReader;
        this.fileWriter = fileWriter;
    }

    /**
     * Populates the transactions list from the JSON file
     * @throws IOException - Throws an exception if the file cannot be read
     */
    private void populateTransactions() throws IOException {
        try {
            transactions = fileReader.convertCurrentFile(Transaction.class, file);
            Collections.sort(transactions);
        }catch (IOException e){
            throw new IOException("Unable to read transactions from file",e);
        }
    }


    /**
     * Gets all transactions from the JSON file
     * @return - The list of transactions
     * @throws IOException - Throws an exception if the file cannot be read
     */
    @Override
    public List<Transaction> getAll() throws IOException {
        try {
            populateTransactions();
        } catch (IOException e) {
            throw new IOException(e);
        }
        return transactions;
    }

    /**
     * Clears the memory of the transactions list
     * Used by the ObservableListClearer interface
     * @see ObservableListClearer
     */
    @Override
    public void clearMemory(){
        transactions = null;
    }

    /**
     * Adds a transaction to the transactions list and saves the list to the JSON file
     * @param transaction - The transaction to be added
     * @return - True if the transaction was added successfully, false otherwise
     */
    @Override
    public boolean add(Transaction transaction){
        try {
            populateTransactions();
            transactions.add(transaction);
            Collections.sort(transactions);
        }catch (IOException e){
            return false;
        }
        return saveTransactions();
    }

    /**
     * Saves the transactions list to the JSON file
     * @return - True if the transactions were saved successfully, false otherwise
     */
    private boolean saveTransactions(){

            boolean success = fileWriter.writeValueToFile(transactions, file);
            txtWriter.writeValueToFile(transactions, new File(GlobalValues.TRANSACTION_TXT));
            clearMemory();
            return success;

    }

}

