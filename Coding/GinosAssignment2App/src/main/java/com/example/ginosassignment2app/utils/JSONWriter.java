package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.User;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class JSONWriter implements IFileWriter{
    /**...
     * This private method is used to write the amended transactionList back to the transactionLogFile
     * @param updatedTransactions Takes new transaction list
     *
     */

    ObjectMapper mapper;

    public JSONWriter(ObjectMapper objectMapper) {
        this.mapper = objectMapper;
    }

    /// Object mapper is used by jackson library to serialize the list into JSON format

    /**...
     * This method overwrites the select log file with new objects
     * @param updatedList - The List of objects to be written to the file
     * @param file - The file to be updated/overwritten
     * @param <T> - The type of objects stored in the list
     * @throws IOException - Throws and exception if file cannot be accessed/updated.
     */
    @Override
    public <T> void writeValueToJSON(List<T> updatedList, File file) throws IOException{
            mapper.writerWithDefaultPrettyPrinter().writeValue(file, updatedList);
    }


    //writes a list of User objects to the Customer.JSON file
    @Override
    public boolean writeToFile(List<User> users, File file)  throws IOException{
        try{
            writeValueToJSON(users, file);
            return true;
        } catch(IOException e){
            e.printStackTrace();
            return false;
        }
    }



    }

