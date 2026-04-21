package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.example.ginosassignment2app.services.interfaces.ITransactionViewService;
import com.example.ginosassignment2app.utils.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/***
 * This class contains logic for loyalty points retrieval and updating.
 */
public class LoyaltyService implements ILoyaltyService {

    private final ISessionManager sessionManager;
    private final IWritableRepo<Transaction> transactionRepositroy;
    private final IUserRepo userRepository;

    /**
     * Constructor for the loyalty service
     * @param pSessionManager - The session manager object from the service container
     * @param transactionRepository - The transaction repository object from the service container
     * @param userRepository - The user repository object from the service container
     */
    public LoyaltyService(ISessionManager pSessionManager, IWritableRepo<Transaction> transactionRepository, IUserRepo userRepository){
        this.sessionManager = pSessionManager;
        this.transactionRepositroy = transactionRepository;
        this.userRepository = userRepository;
    }

    @Override
    public String retrieveLoyaltyPoints() throws IllegalArgumentException {
        IUser user = sessionManager.getCurrentUser();
        if (user == null || user.getAccessLevel() != AccessLevel.CUSTOMER) {
            throw new IllegalArgumentException("No user logged in");
        }
        return String.valueOf(user.getLoyaltyPoints());
    }

    @Override
    public double awardPointsFromLastTransaction() throws RuntimeException {
        IUser user = sessionManager.getCurrentUser();
        
        if (user == null || user.getAccessLevel() != AccessLevel.CUSTOMER) {
            return 0f;
        }
        try {
            List<Transaction> transactions = transactionRepositroy.getAll();
            Transaction lastTransaction = null;

            if (transactions != null) {
                List<Transaction> userTransactions = new ArrayList<>();
//            for (int i = transactions.size() - 1; i >= 0; i--) {
//                if (transactions.get(i).getCustomerID() != null &&
//                    transactions.get(i).getCustomerID().equals(user.getUsername())) {
//                    lastTransaction = transactions.get(i);
//                    System.out.println("Last Transaction: " + lastTransaction);
//                    break;
//                }
//            }

                /// COMMENTED OUT ABOVE AS IT DIDNT GET THE MOST RECENT TRANSACTION, TRANSACTIONS IN THE JSON ARE NOT SORTED.
                /// Below is the code using the user repository and transaction repository rather than file reader and writer
                for (Transaction transaction : transactions) {
                    if (transaction.getCustomerID() != null && transaction.getCustomerID().equals(user.getUsername())) {
                        userTransactions.add(transaction);
                        System.out.println("Transaction: " + transaction);
                    }
                }
                for (Transaction transaction : userTransactions) {
                    Date transactionDate = transaction.getTransactionTime();
                    System.out.println("Transaction: " + transaction);
                    if (lastTransaction == null || transactionDate.after(lastTransaction.getTransactionTime())) {
                        lastTransaction = transaction;
                    }
                }
                System.out.println("Last Transaction: " + lastTransaction);
            }

            if (lastTransaction == null) {
                return 0f;
            }

            double cost = lastTransaction.getCostGBP();


            double earnedPoints = Math.floor(cost);
            if (earnedPoints <= 0) {
                return 0f;
            }

            double newTotal = user.getLoyaltyPoints() + earnedPoints;

            user.setLoyaltyPoints(newTotal);

            try {
                IUser storedUser = userRepository.getUser(user.getUsername());
                storedUser.setLoyaltyPoints(newTotal);
                boolean success = userRepository.update();
                if(success){
                    return earnedPoints;
                }

            } catch (Exception e) {
                System.err.println("Failed to update user loyalty points in datastore.");
            }
        } catch (IOException e) {
            throw new RuntimeException("UNABLE TO RETRIEVE TRANSACTIONS FROM FILE");
        }
        return 0;
    }
}
