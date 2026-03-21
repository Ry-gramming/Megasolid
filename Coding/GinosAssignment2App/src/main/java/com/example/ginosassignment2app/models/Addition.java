package com.example.ginosassignment2app.models;


public class Addition {
    /// Holds Cost Of Addition
    /// Name Of Addition

    private String additionName;
    private float additionCost;
    private String description;


    public Addition(){

    }

    public Addition(String pAdditionName, float pAdditionCost, String pDescription){
        additionName = pAdditionName;
        additionCost = pAdditionCost;
        description = pDescription;
    }

    public float getAdditionCost() {
        return additionCost;
    }

    public String getAdditionName() {
        return additionName;
    }

    public String getDescription() {
            return description;
    }
}
