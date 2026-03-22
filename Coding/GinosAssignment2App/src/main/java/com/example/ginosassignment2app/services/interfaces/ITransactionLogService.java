package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.Transaction;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;

public interface ITransactionLogService {
    String logTransaction(Transaction transaction);
    List<Transaction> generateTransactionList() throws NullPointerException;

}
