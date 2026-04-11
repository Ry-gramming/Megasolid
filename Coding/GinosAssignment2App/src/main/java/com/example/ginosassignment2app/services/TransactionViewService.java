package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.Addition;
import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionViewService;


import java.util.ArrayList;
import java.util.List;

public class TransactionViewService implements ITransactionViewService {

    public TransactionViewService() {
    }
    
    public List<String> getFormattedTransaction(Transaction transaction) {
    try {
        List<String> formattedTransaction = new ArrayList<>();

        List<CartItem> products = transaction.getProducts();

        for (CartItem product : products) {
            String productName = product.getProductName();
            int quantity = product.getQuantity();
            String cost = String.format("£%.2f", product.getCostGBP());
            List<Addition> additions = product.getAdditions();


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


}
