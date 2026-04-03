package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.Product;
import javafx.collections.ObservableList;

/***...
 * This interface is used to define the methods that the cart service must implement.
 */
public interface ICartService {
    ObservableList<Product> getItems();

    float getTotal();

    void add(Product selectedProduct);

    void remove(Product selectedItem);

    void clear();
}
