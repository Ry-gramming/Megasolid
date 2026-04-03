package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.models.Addition;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.interfaces.IMenuService;
import javafx.fxml.FXML;
import org.controlsfx.control.CheckComboBox;

/**
 * This class is the controller to manage interaction between the productMenu Items and the user.
 */
public class ProductController {

    public ProductController(IMenuService menuService){

    }
    @FXML
    private CheckComboBox<String> additions;

    public void initialize()
    {
        additions.getItems().addAll("Hello", "goodbye", "what");
    }

    public void setProduct(Product product){


    }
}
