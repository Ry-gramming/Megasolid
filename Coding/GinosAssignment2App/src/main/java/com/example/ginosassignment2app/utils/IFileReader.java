package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Readable;
import com.sun.source.tree.ReturnTree;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Interface defines the methods that the file reader must implement.
 */
public interface IFileReader {
    /**
     * This method gets converts the JSON objects stored in the file to the required Java Object
     * @param objectType - The type of object to be converted
     * @param file - The file to be converted
     * @return List<T> - The list of objects created from the JSON file
     * @param <T> - The type of object to be created
     * @throws IOException - Unable to read the file
     */
     <T extends Readable> List<T> convertCurrentFile(Class<T> objectType, File file) throws IOException;


}
