package com.example.ginosassignment2app.services.interfaces;

import com.example.ginosassignment2app.models.Product;

import java.util.List;

public interface IMenuService {
    List<Product> getAllProducts();

    void addToCart(Product selectedProduct);
}
