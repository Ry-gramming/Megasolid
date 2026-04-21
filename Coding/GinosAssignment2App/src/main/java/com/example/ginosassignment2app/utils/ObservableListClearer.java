package com.example.ginosassignment2app.utils;

/**
 * Interface defines the method that the observable list clearer must implement.
 * @see javafx.collections.ObservableList
 */
public interface ObservableListClearer {
    /**
     * Clears the list of objects
     * Prevents list objects from remaining in memory
     */
    void clearList();
}
