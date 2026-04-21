package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Recordable;
import com.example.ginosassignment2app.models.User;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * This class handles the writing of JSON files
 */
public class JSONWriter implements IFileWriter{

    /**
     * The jackson object mapper
     * Used to serialize the list of objects to JSON
     */
    private ObjectMapper mapper;

    /**
     * This constructor sets the object mapper to be used by the class
     * @param objectMapper - The object mapper held in the service container
     */
    public JSONWriter(ObjectMapper objectMapper) {
        this.mapper = objectMapper;
    }

    /// Object mapper is used by jackson library to serialize the list into JSON format

    /**
     * This method is used to overwrite a list of objects to a JSON file
     * @param updatedList - The list of objects to be written to the file
     * @param file - The file to be overwritten
     * @param <T> - The type of objects stored in the list extends Recordable interface allowing only recodable objects to be written to the file
     * @throws IOException - Throws an exception if the file cannot be accessed/updated
     * @throws IllegalArgumentException - Throws an exception if the file is not the correct type
     */
    @Override
    public <T extends Recordable> boolean writeValueToJSON(List<T> updatedList, File file){
        /// The first object in the list is used to determine the type of file being written to.
            String requiredJson = updatedList.get(0).getClass().getSimpleName() + "s.JSON";

            /// If the file name matches the required file name, the list is written to the file.
            if (file.getName().equals(requiredJson)) {
                try {
                    mapper.writerWithDefaultPrettyPrinter().writeValue(file, updatedList);
                }catch (IOException e){
                    return false;
                }
            }
            /// If the file name does not match the required file name, an exception is thrown.
            else {
                return false;
            }
            return true;
    }
}

