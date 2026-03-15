package com.example.ginosassignment2app;

import com.example.ginosassignment2app.models.Transaction;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class JSONReader {
    private ObjectMapper objectMapper = new ObjectMapper();
    private File file;

    public JSONReader()
    {}

    /// This method uses Generics
    /// The First <T> is paramater which indicates the method caller will declare what class T is
    /// This allows any class to be used with the method for example <Transaction> <Customer>
    /// The method is to be used in for reading Customer Values for the Authenication and AccountManagement Services
    /// However it can also be used to read the Log files for the TransactionLogService And TransactionViewer
    ///
    /// The <T> parameter represents a class placeholder
    /// Java erases types at run time therefore to get the type of the object recieved Class<T>
    ///
    /// https://www.geeksforgeeks.org/java/generics-in-java/
    /// For Callum, Ryan
    ///
    public  <T> List<T> convertCurrentFile(Class<T> objectType, File file) {

        List<T> jsonList = new ArrayList<>();
        try {
            InputStream inputStream = new FileInputStream(file);

            /// A List of Transaction Objects are stored, getTypeFactory
            jsonList = objectMapper.readValue(inputStream, objectMapper.getTypeFactory().constructCollectionType(List.class, objectType));
            inputStream.close();

            return jsonList;

        }catch (Exception e) {
            e.printStackTrace();
        }
         return jsonList;
    }

}
