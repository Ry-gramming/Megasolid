package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.utils.ObservableListClearer;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

import java.io.IOException;
import java.util.List;

/**
 * This Class Handles interactions between the user and cartView to services (buisness logic).
 */
public class CartController {

    ICartService cartService;

    private final SceneManager sceneManager = App.getSceneManager();

    /**
     * This constructor retrieves the services from the service container and assigns them to the controller variables.
     * @param pCartService - The ICartService object from the service container
     */
    public CartController(ICartService pCartService) {
        this.cartService = pCartService;
    }

    @FXML
    private ListView<CartItem> cartListView;

    @FXML
    private Label totalLabel;

    //automatically displays all items in cart on screen when loaded

    /**
     * Initialise cart view by loading all items in the cart to a list view
     * calculate price
     */
    public void initialize() {
        List<CartItem> cartItems = cartService.getItems();

        cartListView.setItems(cartService.getItems());

        updateTotal();
    }
    //price will be updated whenever an item is added or removed

    /**
     * Update displayed total price based on contents of the cart
     */
    private void updateTotal(){
        double total = cartService.getTotal();
        totalLabel.setText(String.format("£%.2f", total));
    }

    /**
     * Remove currently selected item from the cart
     * Update total price accordingly
     */
    @FXML
    //removes selected item from the cart
    private void removeFromCart(){
        CartItem selectedItem = cartListView.getSelectionModel().getSelectedItem();
        if(selectedItem != null){
            cartService.remove(selectedItem);
            updateTotal();
        }

    }

    /**
     * Clear all items from the cart, update total
     */
    @FXML
    //removes all items from the cart
    private void clearCart(){
        cartService.clear();
        updateTotal();
    }

    /**
     * Navigates user to the checkout
     */
    @FXML
    private void goToCheckout()
    {
        try {
            sceneManager.changeScene(GlobalValues.CHECKOUT_VIEW_FXML);
        }catch (IOException e){

        }
    }

    /**
     * Navigate user back to product menu
     */
    @FXML
    private void backToMenu(){
        try {
            sceneManager.changeScene(GlobalValues.PRODUCT_MENU_FXML);
        }catch (IOException e){
            e.printStackTrace();
        }
    }

}
