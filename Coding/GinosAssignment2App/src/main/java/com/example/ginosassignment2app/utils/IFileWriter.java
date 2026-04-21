package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Recordable;
import com.example.ginosassignment2app.models.User;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Interface defines the methods that the file writer must implement.
 */
public interface IFileWriter {
    /**
     * Serializes a list of java objects into JSON objects and writes them to a file.
     * @param updatedList - The list of java objects
     * @param file - The file to write the JSON objects to
     * @return boolean - True if the JSON objects were written successfully, false otherwise
     * @param <T> - The type of java object stored in the list
     */
    <T extends Recordable> boolean writeValueToJSON(List<T> updatedList, File file);
}
