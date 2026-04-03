package com.example.ginosassignment2app.models;

/**...
 * This class is used to create addition objects
 * these additions are referenced in product objects to add extras to products
 */
public class Addition {
    /// Holds Cost Of Addition
    /// Name Of Addition

    private String additionName;
    private float additionCost;
    private String description;


    public Addition(){

    }

    /***...
     * Constructor for Addition Objects
     * @param pAdditionName - The Name Of The Addition
     * @param pAdditionCost - The Cost Of The Addition
     * @param pDescription -  The Description Of The Addition
     */
    public Addition(String pAdditionName, float pAdditionCost, String pDescription){
        additionName = pAdditionName;
        additionCost = pAdditionCost;
        description = pDescription;
    }

    /***...
     * Getter for Addition Cost
     * @return - The Cost Of The Addition
     */
    public float getAdditionCost() {
        return additionCost;
    }

    /***...
     * Getter for Addition Name
     * @return - The Name Of The Addition
     */
    public String getAdditionName() {
        return additionName;
    }

    /***...
     * Getter for Addition Description
     * @return - The Description Of The Addition
     */
    public String getDescription() {
            return description;
    }
}
