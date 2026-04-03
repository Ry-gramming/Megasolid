package com.example.ginosassignment2app.models;

/***...
 * This enum is used to define the size of a drink
 * The cost multiplier is used to calculate the cost of a drink
 */
public enum DrinkSize {
    SMALL(1f),
    MEDIUM(1.2f),
    LARGE(1.4f);

    private final float costMultipler;

    /**...
     * Constructor for the enum
     * @param costMultipler - The cost multiplier for the drink size
     */
     DrinkSize(float costMultipler){
        this.costMultipler = (float) costMultipler;
    }
}