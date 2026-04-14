package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.AccessLevel;
import com.example.ginosassignment2app.models.IUser;
import com.example.ginosassignment2app.models.Transaction;
import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.interfaces.ILoyaltyService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.services.interfaces.ITransactionLogService;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;

import java.io.File;
import java.util.List;

/***
 * This class contains logic for loyalty points retrieval and updating.
 */
public class LoyaltyService implements ILoyaltyService {

    private final ISessionManager sessionManager;
    private final IFileReader fileReader;
    private final IFileWriter fileWriter;
    private final ITransactionLogService transactionLogService;

    final File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Users.JSON");

    public LoyaltyService(ISessionManager pSessionManager, IFileReader fileReader, IFileWriter fileWriter, ITransactionLogService transactionLogService){
        this.sessionManager = pSessionManager;
        this.fileReader = fileReader;
        this.fileWriter = fileWriter;
        this.transactionLogService = transactionLogService;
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
    public float awardPointsFromLastTransaction() {
        IUser user = sessionManager.getCurrentUser();
        
        if (user == null || user.getAccessLevel() != AccessLevel.CUSTOMER) {
            return 0f;
        }

        
        List<Transaction> transactions = transactionLogService.generateTransactionList();
        Transaction lastTransaction = null;
        if (transactions != null) {
            for (int i = transactions.size() - 1; i >= 0; i--) {
                if (transactions.get(i).getCustomerID() != null &&
                    transactions.get(i).getCustomerID().equals(user.getUsername())) {
                    lastTransaction = transactions.get(i);
                    break;
                }
            }
        }

        if (lastTransaction == null) {
            return 0f;
        }

        float cost = lastTransaction.getCostGBP();

       
        float earnedPoints = (float) Math.floor(cost); 
        if (earnedPoints <= 0) {
            return 0f;
        }
        
        float newTotal = user.getLoyaltyPoints() + earnedPoints;
        
        if (user instanceof User) {
            ((User) user).SetLoyaltyPoints(newTotal);
        }

        
        try {
            List<User> customers = fileReader.convertCurrentFile(User.class, file);
            if (customers != null) {
                for (User customer : customers) {
                    if (customer.getUsername().equals(user.getUsername())) {
                        customer.SetLoyaltyPoints(newTotal);
                        break;
                    }
                }
                fileWriter.writeValueToJSON(customers, file);
            }
        } catch (Exception e) {
            System.err.println("Failed to update user loyalty points in datastore.");
        }

        return earnedPoints;
    }
}
