package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.models.Product;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;

public class ProductController {

    @FXML
    private Label productName;

    @FXML
    private Label productCost;

    @FXML
    private Spinner orderCount;

    @FXML
    private ChoiceBox milkType;

    public void setData(Product product){
        String cost = String.valueOf(product.getCostGBP());
        productCost.setText(cost);
        productName.setText(product.getProductName());


    }

}
