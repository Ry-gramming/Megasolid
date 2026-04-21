package com.example.ginosassignment2app.models;

import java.util.List;

/**
 * This class handles the construction and of product objects
 */
public class Product implements Readable {
    /// HOLDS PRODUCTS INFORMATION
    /// COST
    /// NAME
    /// List of Additions
    /// Description

    /**
     * The name of the product
     */
    private String productName;
    /**
     * The cost of the product
     */
    private double costGBP;
    /**
     * The list of additions
     */
    private List<Addition> additions;

    /**
     * The description of the product
     */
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
