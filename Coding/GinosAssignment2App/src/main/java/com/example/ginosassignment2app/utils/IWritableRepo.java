package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Transaction;

/**
 * This interface is used to define the methods that the writable repository must implement.
 * Extends IRepository to provide methods for reading data.
 * @param <T> The type of object that the repository will store
 */
public interface IWritableRepo<T> extends IRepository<T> {
    /**
     * Adds an item to the repository.
     * @param item - The item to be added.
     * @return boolean - True if the item was added successfully, false otherwise.
     */
    boolean add(T item);
}
