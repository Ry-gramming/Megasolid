package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionViewService;
import com.example.ginosassignment2app.utils.IRepository;
import com.example.ginosassignment2app.utils.IWritableRepo;
import com.example.ginosassignment2app.utils.ObservableListClearer;
import com.example.ginosassignment2app.utils.TransactionRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;


import java.util.ArrayList;
import java.util.List;

/**
 * This class handles all interactions between the user and TransactionView to services (buisness logic).
 */
public class TransactionViewService implements ITransactionViewService, ObservableListClearer {

    private final IWritableRepo<Transaction> transactionRepository;
    private ObservableList<Transaction> transactions;

    /**
     * Constructor for TransactionViewService
     * @param transactionRepository - The transaction repository object from the service container
     */
    public TransactionViewService(IWritableRepo<Transaction> transactionRepository) {
        this.transactionRepository = transactionRepository;
    }



    public ObservableList<Transaction> getTransactions(){
        try {
            transactions = FXCollections.observableArrayList(transactionRepository.getAll());
        }catch (RuntimeException e){
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error loading transactions");
        }
        return transactions;
    }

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


    @Override
    public void clearList() {
        if(transactions != null){
            transactions.clear();
        }
    }
}
