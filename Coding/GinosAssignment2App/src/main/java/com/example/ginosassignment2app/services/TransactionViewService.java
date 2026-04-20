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


import java.util.ArrayList;
import java.util.List;

public class TransactionViewService implements ITransactionViewService, ObservableListClearer {

    private final IWritableRepo transactionRepository;
    private ObservableList<Transaction> transactions;
    public TransactionViewService(IWritableRepo transactionRepository) {
        this.transactionRepository = transactionRepository;
    }



    public ObservableList<Transaction> getTransactions(){
        transactions = FXCollections.observableArrayList(transactionRepository.getAll());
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
