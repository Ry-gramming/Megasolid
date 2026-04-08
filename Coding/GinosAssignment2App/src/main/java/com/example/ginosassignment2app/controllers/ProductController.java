package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.models.Addition;
import com.example.ginosassignment2app.models.Cart;
import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import org.controlsfx.control.CheckComboBox;

import java.util.List;

/**
 * This class is the controller to manage interaction between the productMenu Items and the user.
 */
public class ProductController {

    private ICartService cartService;

    private List<Addition> additions;

    private List<Addition> selectedAdditions;

    private Product currentProduct;

    private int quantity;

    private float total;

    public ProductController(ICartService cartService)
    {
        this.cartService = cartService;
    }

    @FXML
    private Label nameLabel;
    @FXML
    private Label priceLabel;
    @FXML
    private Label descriptionLabel;

    @FXML
    private CheckComboBox<Addition> additionsBox;

    @FXML
    private Spinner<Integer> quantitySpinner;

    @FXML
    public void initialize()
    {
        quantity = 1;
        quantitySpinner.setValueFactory( new SpinnerValueFactory.IntegerSpinnerValueFactory(1,10,1));

        quantitySpinner.valueProperty().addListener((change, oldVal, newVal) -> {updateQuantity();
        });

        additionsBox.getCheckModel().getCheckedItems().addListener((ListChangeListener<Addition>) change->{updateAdditions();});
    }

    @FXML
    public void setProduct(Product product)
    {
        currentProduct = product;
        total = currentProduct.getCostGBP();
        quantitySpinner.getValueFactory().setValue(1);
        additionsBox.getItems().clear();
        System.out.println(currentProduct.getProductName());
        nameLabel.setText(currentProduct.getProductName());
        priceLabel.setText(String.format("£%.2f", total));
        descriptionLabel.setText(currentProduct.getProductDescription());

        additions = currentProduct.getAdditions();

        for(Addition addition : additions){
            this.additionsBox.getItems().add(addition);
        }
    }
    @FXML
    private void updateAdditions(){
        selectedAdditions = additionsBox.getCheckModel().getCheckedItems();
        if(selectedAdditions != null)
        {
            updatePriceLabel();
        }


    }

    @FXML
    private void updateQuantity()
    {
        quantity = quantitySpinner.getValue();
        updatePriceLabel();
    }
    @FXML
    private void updatePriceLabel()
    {
        total = currentProduct.getCostGBP();

        if(selectedAdditions != null)
        {
            for (Addition addition : selectedAdditions) {
                if(addition != null) {
                    total += addition.getAdditionCost();
                }
            }
        }

        total = total * quantity;

        priceLabel.setText(String.format("£%.2f", total));
    }

    @FXML
    private void addToCart(ActionEvent event)
    {
        CartItem cartItem = new CartItem(currentProduct, quantity, selectedAdditions);
        cartService.add(cartItem);
    }


}



