package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.services.interfaces.ICartService;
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


    public CartController(ICartService pCartService) {
        this.cartService = pCartService;
    }

    @FXML
    private ListView<CartItem> cartListView;

    @FXML
    private Label totalLabel;

    //automatically displays all items in cart on screen when loaded
    public void initialize() {
        List<CartItem> cartItems = cartService.getItems();

        cartListView.setItems(cartService.getItems());

        updateTotal();
    }
    //price will be updated whenever an item is added or removed
    private void updateTotal(){
        double total = cartService.getTotal();

        totalLabel.setText(String.format("£%.2f", total));
    }

    @FXML
    //removes selected item from the cart
    private void removeItem(){
        CartItem selectedItem = cartListView.getSelectionModel().getSelectedItem();
        if(selectedItem != null){
            cartService.remove(selectedItem);
            updateTotal();
        }

    }


    @FXML
    //removes all items from the cart
    private void clearCart(){
        cartService.clear();
        updateTotal();
    }


    @FXML
    private void goToCheckout()
    {
        try {
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/checkoutView.fxml");
        }catch (IOException e){

        }
    }
    @FXML
    private void backToMenu(){
        try {
            sceneManager.changeScene("/com/example/ginosassignment2app/FXML/productMenu.fxml");
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
