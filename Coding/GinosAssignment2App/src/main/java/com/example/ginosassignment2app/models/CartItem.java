package com.example.ginosassignment2app.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class CartItem {

    @JsonProperty("productName")
    private String productName;
    @JsonProperty("costGBP")
    private double costGBP;

    @JsonProperty("additions")
    private List<Addition> additions;

    @JsonProperty("quantity")
    private int quantity;

    @JsonCreator
    public CartItem(@JsonProperty("productName") String pProductName,
                    @JsonProperty("quantity") int pQuantity,
                    @JsonProperty("additions") List<Addition> additions,
                    @JsonProperty("costGBP") double costGBP)
    {
        this.productName = pProductName;
        this.costGBP = costGBP;
        this.additions = additions;
        this.quantity = pQuantity;
    }

    public CartItem(Product pProduct, int pQuantity, List<Addition> selectedAdditions)
    {
        this.productName = pProduct.getProductName();
        this.costGBP = pProduct.getCostGBP();
        this.additions = selectedAdditions;
        this.quantity = pQuantity;
    }

    public double getCostGBP(){
        double cost = costGBP;
        return cost * quantity;
    }
    public int getQuantity(){
        return quantity;
    }

    public String getProductName() {
        return productName;
    }

    public List<Addition> getAdditions(){
        return additions;
    }


    public String toString() {
        return productName + " Quantity: " + quantity;
    }

}
