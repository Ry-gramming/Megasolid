package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.models.Addition;
import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import org.controlsfx.control.CheckComboBox;

import java.util.List;

/**
 * This class is the controller to manage interaction between the productMenu Items and the user.
 * Resources Used
 * Andrey (2011) https://stackoverflow.com/questions/8434787/how-to-create-custom-components-in-javafx-2-0-using-fxml
 */
public class ProductController {

    /**
     * The ICartService object from the service container
     */
    private final ICartService cartService;

    /**
     * The list of additions for the current product
     */
    private List<Addition> additions;

    /**
     *  The list of selected additions
     */
    private List<Addition> selectedAdditions;

    /**
     * The current product being displayed
     */
    private Product currentProduct;

    /**
     * The quantity selected by the user
     */
    private int quantity;

    /**
     * The total cost of the product with selected additions and quantity
     */
    private Double total;

    /**
     * Constructor for ProductController
     * @param cartService - The ICartService object from the service container
     */
    public ProductController(ICartService cartService)
    {
        this.cartService = cartService;
    }

    /**
     * The labels for the product name
     */
    @FXML
    private Label nameLabel;
    /**
     * The labels for the product price
     */
    @FXML
    private Label priceLabel;
    /**
     * The labels for the product description
     */
    @FXML
    private Label descriptionLabel;

    /**
     * The check combo box used to select and display product additions
     */
    @FXML
    private CheckComboBox<Addition> additionsBox;

    /**
     * The spinner used to select the quantity of the product
     */
    @FXML
    private Spinner<Integer> quantitySpinner;

    /**
     * Initialises the product controller
     * Sets up the quantity spinner and adds a listener to update the price label when the quantity is changed
     * Adds a listener to update the price label when the selected additions change
     */
    @FXML
    public void initialize()
    {
        quantity = 1;
        quantitySpinner.setValueFactory( new SpinnerValueFactory.IntegerSpinnerValueFactory(1,10,1));

        quantitySpinner.valueProperty().addListener((change, oldVal, newVal) -> {updateQuantity();
        });

        additionsBox.getCheckModel().getCheckedItems().addListener((ListChangeListener<Addition>) change->{updateAdditions();});
    }

    /**
     * Sets the current product to be displayed in the product controller
     * Updates the price label and adds the product additions to the check combo box
     * Clears the selected additions list
     *
     * @param product - The product to be displayed
     */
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

    /**
     * Updates the price label when the selected additions change
     */
    @FXML
    private void updateAdditions(){
        selectedAdditions = additionsBox.getCheckModel().getCheckedItems();
        if(selectedAdditions != null)
        {
            updatePriceLabel();
        }


    }

    /**
     * Updates the price label when the quantity is changed
     */
    @FXML
    private void updateQuantity()
    {
        quantity = quantitySpinner.getValue();
        updatePriceLabel();
    }

    /**
     * Updates the price label with the total cost of the product with selected additions and quantity
     *
     */
    @FXML
    private void updatePriceLabel()
    {
        if(currentProduct == null) return;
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



