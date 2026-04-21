package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionViewService;
import com.example.ginosassignment2app.utils.IRepository;
import com.example.ginosassignment2app.utils.IWritableRepo;
import com.example.ginosassignment2app.utils.ObservableListClearer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * This class handles all interactions between the user and TransactionView to services (buisness logic).
 */
public class TransactionViewService implements ITransactionViewService, ObservableListClearer {

    /**
     * The transaction repository object from the service container
     */
    private final IRepository<Transaction> transactionRepository;
    /**
     * The list of transactions selectable in the transaction view
     */
    private ObservableList<Transaction> transactions;

    /**
     * Constructor for TransactionViewService
     * Sets the transaction repository object
     * Used by the TransactionViewController
     * @param transactionRepository - The transaction repository object from the service container
     * @see IRepository
     */
    public TransactionViewService(IWritableRepo<Transaction> transactionRepository) {
        this.transactionRepository = transactionRepository;
    }


    /**
     * Gets the list of transactions from the repository
     * @return - The list of transactions
     * @see Transaction
     */
    public ObservableList<Transaction> getTransactions(){
        try {
            transactions = FXCollections.observableArrayList(transactionRepository.getAll());
        }catch (IOException e){
            transactions = FXCollections.observableArrayList();
        }
        return transactions;
    }

    /**
     * Formats the transaction into a list of strings
     * @param transaction - The transaction to be formatted.
     * @return List<String> - The formatted transaction.
     * @see Transaction
     */
    public List<String> getFormattedTransaction(Transaction transaction) {
        if (transaction == null || transaction.getProducts() == null || transaction.getProducts().isEmpty()) {
            return List.of("No Transactions Found");
        }
        List<String> formattedTransaction = new ArrayList<>();

        List<CartItem> products = transaction.getProducts();

        for (CartItem product : products) {
            String productName = product.getProductName();
            int quantity = product.getQuantity();
            String cost = String.format("£%.2f", product.getCostGBP());


            String formattedItem = STR."""
                    Product Name: \{productName} : Cost: \{cost}
                    Quantity: \{quantity}
                    Additions: \{product.getAdditions()}
                   """;
            formattedTransaction.add(formattedItem);

        }
        return formattedTransaction;
    }


    /**
     * Clears the list of transactions
     * Used by the ObservableListClearer interface
     * @see ObservableListClearer
     */
    @Override
    public void clearList() {
        if(transactions != null){
            transactions.clear();
        }
    }
}
