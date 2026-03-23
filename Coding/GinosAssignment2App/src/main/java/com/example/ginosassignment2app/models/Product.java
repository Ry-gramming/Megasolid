package com.example.ginosassignment2app.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;

import java.util.List;
import java.util.Map;
import java.util.Objects;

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

    @SuppressWarnings("unchecked")
    @JsonProperty("additions")
    private void unpackNested(Map<String, Object> addition){
        additions = (List<Addition>) addition.get("additions");
    }
}
