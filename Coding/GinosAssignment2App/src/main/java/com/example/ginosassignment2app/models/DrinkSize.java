package com.example.ginosassignment2app.models;

public enum DrinkSize {
    SMALL(1f),
    MEDIUM(1.2f),
    LARGE(1.4f);

    private final float costMultipler;

     DrinkSize(float costMultipler){
        this.costMultipler = (float) costMultipler;
    }

}