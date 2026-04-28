package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * this class contains all the logic used for the cart
 */
public class CartService implements ICartService {

    // A JavaFX list that automatically notifies the UI whenever it changes
    //made with the help of Villan.M(2023) https://genuinecoder.com/javafx-observable-list-tutorial/

    /**
     * JavaFX Observable list that holds all the items currently in the cart.
     * Used so that the UI updates automatically whenever items are added or removed.
     */
    private final ObservableList<CartItem> cart = FXCollections.observableArrayList();

    /**
     *  Adds CartItem to the cart if it is not null.
     * @param product - the item to add to the cart
     */
    // adds product from the menu into the cart
    public void add(CartItem product){
        if(product != null){
            cart.add(product);
        }
    }

    /**
     * Removes the specified item form the cart
     * @param product - the product to be removed
     */
    //removes item from cart
    public void remove(CartItem product)
    {
        cart.remove(product);
    }
    //returns all items currently in the cart

    /**
     * Returns an observable list of all items currently in the cart
     * the UI will automatically update when the list changes
     * @return - an Observable list of CartItem objects
     */
    public ObservableList<CartItem> getItems()
    {
        return cart;
    }
    //calculates total cost of the items

    /**
     * Calculates the total cost of all items in the cart
     * Each items total cost is calculated as:
     * <pre>
     *     cost = itemPrice * quantity
     * </pre>
     * @return - the total cost of the cart
     */
    public double getTotal(){
        double total = 0;
        
        for(CartItem product : cart )
        {
            double productTotal = product.getCostGBP() * product.getQuantity();

            total += productTotal;
        }
        return total;
    }
    //removes everything from the cart

    /**
     * Clear all items from the cart
     */
    public void clear(){
        cart.clear();
    }
}
