package com.example.ginosassignment2app.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Date;
import java.util.List;

/**
 * This class handles the construction and of transaction objects
 * The class implements the comparable interface to allow for use of collection.sort.
 * FasterXML(2025)
 */
public class Transaction implements Comparable<Transaction>, Recordable, Readable {
    /// Holds - CustomerID, TransactionTime, Items Purchased, Cost Of Purchase
/// Variables for transaction fields

    /**
     * The ID of the customer who made the transaction
     */
    @JsonProperty ("customerID")
    private String customerID;
    /**
     * The time the transaction was made
     */
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    @JsonProperty ("transactionTime")
    private Date transactionTime;
    /**
     * The products purchased including additions
     */
    @JsonProperty ("products")
    private List<CartItem> products;
    /**
     * The cost of the transaction
     */
    @JsonProperty ("costGBP")
    private double costGBP;

    /**
     * Default Constructor for Transaction Objects
     */
    public Transaction(){

    }

    /**
     * Constructor for Transaction Objects
     * @param pCustomerID - The ID of the customer who made the transaction
     * @param transactionTime - The time the transaction was made
     * @param pProducts - The products purchased including additions
     * @param pCostGBP - The cost of the transaction
     */
    public Transaction(String pCustomerID, Date transactionTime, List<CartItem> pProducts, double pCostGBP) {
        customerID = pCustomerID;
        this.transactionTime = transactionTime;
        this.products = pProducts;
        this.costGBP = pCostGBP;
    }


    /**
     * The getter for the customerID
     * @return - The customerID
     */
    public String getCustomerID() {
        return customerID;
    }

    /**
     * The getter for the transactionTime
     * @return - The transactionTime
     */
    public Date getTransactionTime() {
        return transactionTime;
    }

    /**
     * The getter for the products
     * @return - The products
     */
    public List<CartItem> getProducts()
    {
        return products;
    }

    /**
     * The getter for the costGBP
     * @return - The costGBP
     */
    public double getCostGBP()
    {
        return costGBP;
    }

    public String toString(){
        String cost = String.format("£%.2f", costGBP);
        return "Customer: " + customerID + ", Date: " + transactionTime + ", " + cost;
    }

    /**
     * This method is used to sort the transaction list by date
     * The method compares the date of this object with the date of object o (The another object in the collection)
     * The method returns a negative or positive integer or zero, indicating if object o should go before or after this object
     * This method is used by the collection.sort() method
     * 1 = o is before this
     * 0 = o is the same as this
     * -1 = o is after this
     * @param o - The object to be compared
     * @return -1, 0 or 1 - The result of the comparison defines the position of this object in the sorted list.
     */
    @Override
    public int compareTo(Transaction o) {
        ///As o is being compared to this, the sort will put newer dates before older
        ///This is due to the Compare function returning a + - or =
        ///If the first transaction in this case o comes before the second transaction, a -1 is return and the opposite for coming after

        Transaction t1 = this;
        Transaction t2 = o;

        /// THE RETURNED NUMBER WILL ALWAYS DICTATE THE POSITION OF OBJECT T1
        /// FLIPPING THE OBJECT FLIPS MEANS THE OPPOSITE RESULT WILL BE RETURNED CAUSES A REVERSED ORDER
        return t2.getTransactionTime().compareTo(t1.getTransactionTime());
    }
}
