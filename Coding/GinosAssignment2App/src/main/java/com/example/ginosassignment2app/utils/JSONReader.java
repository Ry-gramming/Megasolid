package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Readable;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/***
 * This class handles all reading of JSON files
 */

/// Resource used for the implementation of jackson library the documentation by (Baeldung (2023) https://www.baeldung.com/jackson see design doc reference list
public class JSONReader implements IFileReader {

    /**
     * The jackson object mapper
     * Used to Deserialize JSON into java objects
     */
    private final ObjectMapper objectMapper;

    /**
     * Constructor for JSONReader
     * @param objectMapper - The object mapper held in the service container
     */
    public JSONReader(ObjectMapper objectMapper)
    {
        this.objectMapper = objectMapper;
    }

    /// This method uses Generics
    /// The First <T> is paramater which indicates the method caller will declare what class T is
    /// This allows any class to be used with the method for example <Transaction> <Customer>
    /// The method is to be used in for reading Customer Values for the Authenication and AccountManagement Services
    /// However it can also be used to read the Log files for the TransactionLogService And TransactionViewer
    ///
    /// The <T> parameter represents a class placeholder
    /// Java erases types at run time therefore to get the type of the object recieved Class<T>
    ///
    /// Resource used for the implementation of generics by (GeeksforGeeks (2025) https://www.geeksforgeeks.org/java/generics-in-java/
    ///

    /**
     * Method converts JSON objects into java objects.
     * @param objectType - The type of objects stored within the file
     * @param file - The JSON file to be converted into a List of objects
     * @return - A list of objects created using data stored within the file
     * @param <T> - A class chosen by the method caller to indicate which type of JAVA object the store JSON objects should be created into.
     */
    public <T extends Readable> List<T> convertCurrentFile(Class<T> objectType, File file) throws IOException {

            List<T> jsonList;

            try {
                InputStream inputStream = new FileInputStream(file);
                /// A List of Transaction Objects are stored, getTypeFactory
                /// objectMapper -  used to parse  and convert JSON into java object
                /// getTypeFactory - provides a way to define generic types so jackson knows what object to create
                /// constructCollectionType - used to define Collection type and tpye of objects stored in the collection.
                jsonList = objectMapper.readValue(inputStream, objectMapper.getTypeFactory().constructCollectionType(List.class, objectType));

                inputStream.close();

            }catch (DatabindException e){
                InputStream inputStream = new FileInputStream(file);
                BufferedWriter writer = new BufferedWriter(new FileWriter(file));
                writer.write("[]");
                writer.close();
                inputStream.close();
                return new ArrayList<>();
            }catch(IOException e){
                throw new IOException("Unable to read file",e);
            }
            return jsonList;
    }
}
