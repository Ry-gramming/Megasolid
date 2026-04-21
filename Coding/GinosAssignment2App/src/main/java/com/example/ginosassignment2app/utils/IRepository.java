package com.example.ginosassignment2app.utils;

import java.io.IOException;
import java.util.List;

/**
 * Interface defines the methods that the repository must implement.
 * @param <T> The type of object that the repository will store
 */
public interface IRepository<T> {
    /**
     * Clears the memory of the repository
     */
    void clearMemory();

    /**
     * Gets all the objects from the repository
     * @return - A list of objects
     * @throws IOException - If there is an error reading the file
     */
    List<T> getAll() throws IOException;
}
