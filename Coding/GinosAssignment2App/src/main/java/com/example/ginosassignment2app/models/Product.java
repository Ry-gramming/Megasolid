package com.example.ginosassignment2app.models;

import com.fasterxml.jackson.annotation.JsonUnwrapped;

import java.util.List;

/**...
 * This class is used to create product objects
 */
public class Product {
    /// HOLDS PRODUCTS INFORMATION
    /// COST
    /// NAME
    /// List of Additions
    /// Description

    private String productName;
    private float costGBP;

    private List<Addition> additions;

    private String productDescription;

    public Product(){
    }


    public Product(String pProductName, float pCostGBP, List<Addition> pAdditions, String pProductDescription) {
        productName = pProductName;
        costGBP = pCostGBP;
        additions = pAdditions;
        productDescription = pProductDescription;
    }

    @Override
    public String toString() {
        return productName;
    }

    public String getProductName() {
        return productName;
    }

    public float getCostGBP(){
        return costGBP;
    }

    public List<Addition> getAdditions(){
        return additions;
    }

    public String getProductDescription(){
        return productDescription;
    }
}
