package com.example.ginosassignment2app.models;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public class Transaction implements Comparable<Transaction> {
    /// Holds - CustomerID, TransactionTime, Items Purchased, Cost Of Purchase

    private String customerID;
    private Date transactionTime;
    private List<Product> products;
    private float costGBP;

    public Transaction(){

    }

    public Transaction(String pCustomerID, Date transactionTime) {
        customerID = pCustomerID;
        this.transactionTime = transactionTime;

    }

    public String getCustomerID() {
        return customerID;
    }
    public Date getTransactionTime() {
        return transactionTime;
    }
    public List<Product> getProducts() {return products;}
    public float getCostGBP() {return costGBP;}


    /**...
     * This method compares this transaction with another transaction for collection ordering
     * Allows for the use of Collection.sort() method
     * is used to check if "o.transaction" should be before or after "this.transaction"
     *
     *
     * The method compares the date of this object with the date of object o (The another object in the collection)
     * @param o (The object to be compared)
     * @return a negative or positive integer or zero, indicating if object o should go before or after this object
     */
    @Override
    public int compareTo(Transaction o) {
        ///As o is being compared to this, the sort will put newer dates before older
        ///This is due to the Compare function returning a + - or =
        ///If the first transaction in this case o comes before the second transaction an - is return and the opposite for coming after

        return this.getTransactionTime().compareTo(o.getTransactionTime());
    }
}
