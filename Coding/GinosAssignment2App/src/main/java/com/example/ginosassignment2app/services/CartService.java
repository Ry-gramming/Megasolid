package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CartService implements ICartService {

    // A JavaFX list that automatically notifies the UI whenever it changes
    //made with the help of https://genuinecoder.com/javafx-observable-list-tutorial/
    private final ObservableList<CartItem> cart = FXCollections.observableArrayList();


    // adds product from the menu into the cart
    public void add(CartItem product){
        if(product != null){
            cart.add(product);
        }
    }
    //removes item from cart
    public void remove(CartItem product)
    {
        cart.remove(product);
    }
    //returns all items currently in the cart
    public ObservableList<CartItem> getItems()
    {
        return cart;
    }
    //calculates total cost of the items
    public float getTotal(){
        float total = 0;
        
        for(CartItem product : cart )
        {
            float productTotal = product.getCostGBP() * product.getQuantity();

            total += productTotal;
        }
        return total;
    }
    //removes everything from the cart
    public void clear(){
        cart.clear();
    }
}
