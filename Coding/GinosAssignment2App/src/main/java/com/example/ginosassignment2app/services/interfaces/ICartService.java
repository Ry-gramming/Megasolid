package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.CartItem;
import javafx.collections.ObservableList;

/***
 * This interface is used to define the methods that the cart service must implement.
 */
public interface ICartService {
    ObservableList<CartItem> getItems();

    double getTotal();

    void add(CartItem selectedProduct);

    void remove(CartItem selectedItem);

    void clear();
}
