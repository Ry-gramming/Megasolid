package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.Addition;
import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionViewService;
import com.example.ginosassignment2app.utils.ObservableListClearer;
import com.example.ginosassignment2app.utils.TransactionRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


import java.util.ArrayList;
import java.util.List;

public class TransactionViewService implements ITransactionViewService, ObservableListClearer {

    private final TransactionRepository transactionRepository;
    private ObservableList<Transaction> transactions;
    public TransactionViewService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }



    public ObservableList<Transaction> getTransactions(){
        transactions = FXCollections.observableArrayList(transactionRepository.getTransactions());
        return transactions;
    }

    public List<String> getFormattedTransaction(Transaction transaction) {
    try {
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
    }catch (NullPointerException e ){
        return List.of("No Transactions Found");
    }
    }


    @Override
    public void clearList() {
        if(transactions != null){
            transactions.clear();
        }
    }
}
