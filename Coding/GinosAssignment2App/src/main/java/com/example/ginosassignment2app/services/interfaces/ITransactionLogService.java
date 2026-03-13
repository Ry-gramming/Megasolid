package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.Transaction;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

public interface ITransactionLogService {
    public String logTransaction(Transaction transaction);
    private List<Transaction> generateTransactionList(){
        return  new ArrayList<Transaction>();
    };
}
