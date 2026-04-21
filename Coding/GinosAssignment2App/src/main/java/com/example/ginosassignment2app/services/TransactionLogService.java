package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.CartItem;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.example.ginosassignment2app.utils.IWritableRepo;
import javafx.scene.control.Alert;

import java.util.Date;
import java.util.List;

/**
 * Class handles all transaction log operations
 *
 */
public class TransactionLogService implements ITransactionLogService {
    ///  This class will contain logic for Transaction logging
    /// Class will be used by the TransactionLogService

    /// Ryan
    ///

    /**
     * The transaction repository object from the service container
     */
    private final IWritableRepo<Transaction> transactionRepository;

    /**
     * Constructor for TransactionLogService
     * @param pTransactionRepository - The transaction repository object from the service container
     * @see IWritableRepo
     */
    public TransactionLogService(IWritableRepo<Transaction> pTransactionRepository) {
        this.transactionRepository = pTransactionRepository;
    }



    /**
     * Logs a transaction.
     * @param customerName - The name of the customer.
     * @param items - The list of items in the transaction.
     * @param totalCost - The total cost of the transaction.
     * @return boolean - True if the transaction was logged successfully, false otherwise.
     */
    /// FIX BREAKS SRP
    @Override
    public boolean logTransaction(String customerName, List<CartItem> items, double totalCost) {

        if(customerName == null || items == null || totalCost == 0 || items.isEmpty()){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Invalid Transaction");
            alert.setContentText("Transaction cannot be logged");
            alert.showAndWait();
            return false;
        }
        Transaction transaction = new Transaction(customerName, new Date(), items, totalCost);

        if(transactionRepository.add(transaction)) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success");
            alert.setHeaderText("Transaction Logged");
            alert.setContentText("Transaction has been logged");
            alert.showAndWait();
            return true;
        }else {
            return false;
        }



    }
}
