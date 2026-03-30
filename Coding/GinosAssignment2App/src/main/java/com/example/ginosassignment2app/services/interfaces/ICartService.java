package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.Product;
import javafx.collections.ObservableList;

public interface ICartService {
    ObservableList<Product> getItems();

    float getTotal();

    void add(Product selectedProduct);

    void remove(Product selectedItem);

    void clear();
}
