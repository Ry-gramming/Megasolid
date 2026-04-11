package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.Transaction;

import java.util.List;

public interface ITransactionViewService {
    public List<String> getFormattedTransaction(Transaction transaction);
}
