package com.example.ginosassignment2app.models;

import java.util.List;

/**
 * This class is used to create product objects
 */
public class Product implements Readable {
    /// HOLDS PRODUCTS INFORMATION
    /// COST
    /// NAME
    /// List of Additions
    /// Description

    private String productName;
    private double costGBP;

    private List<Addition> additions;

    private String productDescription;

    /***
     * Constructor for Product Objects
     * @param pProductName - The Name Of The Product
     * @param pCostGBP - The Cost Of The Product
     * @param pAdditions - The Additions Of The Product
     * @param pProductDescription - The Description Of The Product
     */
    public Product(String pProductName, double pCostGBP, List<Addition> pAdditions, String pProductDescription) {
        productName = pProductName;
        costGBP = pCostGBP;
        additions = pAdditions;
        productDescription = pProductDescription;
    }

    public Product(){

    }

    public String toString() {
        return productName;
    }

    public String getProductName() {
        return productName;
    }

    public double getCostGBP(){
        return costGBP;
    }

    public List<Addition> getAdditions(){
        return additions;
    }

    public String getProductDescription(){
        return productDescription;
    }
}
