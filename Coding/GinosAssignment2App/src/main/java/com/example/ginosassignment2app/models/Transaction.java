package com.example.ginosassignment2app.models;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

/**...
 * This class handles the construction and of transaction objects
 * The class implements the comparable interface to allow for use of collection.sort.
 */
public class Transaction implements Comparable<Transaction> {
    /// Holds - CustomerID, TransactionTime, Items Purchased, Cost Of Purchase
/// Variables for transaction fields
    private String customerID;
    private Date transactionTime;
    private List<Product> products;
    private float costGBP;

    public Transaction(){

    }

    public Transaction(String pCustomerID, Date transactionTime, List<Order> order) {
        customerID = pCustomerID;
        this.transactionTime = transactionTime;
      //  this.products = order.getProducts();
       // this.costGBP = order.getCost();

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

        Transaction t1 = this;
        Transaction t2 = o;

        //T1 > O = +1
        //T1 = T2 = 0
        //T1 < T2 = -1

        /// THE RETURNED NUMBER WILL ALWAYS DICTATE THE POSITION OF OBJECT T1
        /// FLIPPING THE OBJECTS FLIPS MEANS THE OPPOSITE RESULT WILL BE RETURNED CAUSES A REVERSED ORDER
        System.out.println(t2.transactionTime.compareTo(t1.transactionTime));
        return t2.getTransactionTime().compareTo(t1.getTransactionTime());
    }
}
