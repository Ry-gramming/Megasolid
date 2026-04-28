package com.example.ginosassignment2app.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/**
 * This class handles the construction and of cart item objects
 * Resources used: FasterXML(2025) https://github.com/FasterXML/jackson-annotations/wiki/Jackson-Annotations
 */
public class CartItem implements Readable {

    /**
     * Holds the product name
     */
    @JsonProperty("productName")
    private String productName;
    /**
     * Holds the cost of the product
     */
    @JsonProperty("costGBP")
    private double costGBP;

    /**
     * holds the list of selected additions
     */
    @JsonProperty("additions")
    private List<Addition> additions;
    /**
     * Holds the quantity of the product
     */

    @JsonProperty("quantity")
    private int quantity;

    /**
     * A flag to indicate whether the cart item is being created from JSON
     */
    private final boolean fromJSON;

    /**
     * Constructor for CartItem
     * Used for creating cart items from JSON
     * @param pProductName - The name of the product
     * @param pQuantity - The quantity of the product
     * @param additions - The list of selected additions
     * @param costGBP - The cost of the product
     */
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
        this.fromJSON = true;
    }

    /**
     * Constructor for CartItem
     * Used for creating cart items from the product page
     * @param pProduct - The product object
     * @param pQuantity - The quantity of the product
     * @param selectedAdditions - The list of selected additions
     */
    public CartItem(Product pProduct, int pQuantity, List<Addition> selectedAdditions)
    {
        this.productName = pProduct.getProductName();
        this.costGBP = pProduct.getCostGBP();
        this.additions = selectedAdditions;
        this.quantity = pQuantity;
        this.fromJSON = false;
    }

    /**
     * Calculates the total cost of the product
     * @return - The total cost of the product
     */
    public double getCostGBP(){
        double cost = costGBP;
        if(fromJSON){
            return cost;
        }
        if(additions != null){
            for (Addition addition : additions) {
                cost += addition.getAdditionCost();
            }
        }
        return cost;
    }

    /**
     * Getter for quantity
     * @return - The quantity of the product
     */
    public int getQuantity(){
        return quantity;
    }

    /**
     * Getter for product name
     * @return - The name of the product
     */
    public String getProductName() {
        return productName;
    }

    /**
     * Getter for the list of selected additions
     * @return - The list of selected additions
     */
    public List<Addition> getAdditions(){
        return additions;
    }

    /**
     * Overrides the toString method to return the product name and quantity rather than the object instance
     * @return - The product name and quantity
     */
    public String toString() {

        return productName + " Quantity: " + quantity;
    }

}
