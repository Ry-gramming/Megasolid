package com.example.ginosassignment2app;

import com.example.ginosassignment2app.models.Transaction;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class JSONWriter {
    /**...
     * This private method is used to write the amended transactionList back to the transactionLogFile
     * @param updatedTransactions Takes new transaction list
     *
     */

    ObjectMapper mapper = new ObjectMapper();
    public <T> void writeValueToJSON(List<T> updatedList, File file){
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, updatedList);
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
