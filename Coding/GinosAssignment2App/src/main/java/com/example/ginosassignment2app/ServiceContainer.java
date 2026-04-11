package com.example.ginosassignment2app;

import com.example.ginosassignment2app.services.*;
import com.example.ginosassignment2app.services.SessionManager;
import com.example.ginosassignment2app.services.interfaces.*;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;
import com.example.ginosassignment2app.utils.JSONReader;
import com.example.ginosassignment2app.utils.JSONWriter;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * This Class Holds All Services To Be Used By Controller
 */
public class ServiceContainer {

    //Concrete Services

    //Declares Interface Variables for each service
    private final IAuthenticationService authenticationService;
    private final IAccountManagementService accountManagementService;
    private final IAccountCreationService accountCreationService;
    private final ICheckoutService checkoutService;
    private final ITransactionLogService transactionLogService;
    private final IMenuService menuService;
    private final ILoyaltyService loyaltyService;
    private final ISessionManager sessionController;
    private final IUserController userController;
    private final ICartService cartService;
    private final ITransactionViewService transactionViewService;




    //
    private final ObjectMapper objectMapper = new ObjectMapper();


    //Service Container Constructor
    //Instantiates all services and holds them within variables.

    /***
     * Constructor for the ServiceContainer#
     * Creates all services and stores them in variables.
     *
     */
    public ServiceContainer() {

        //Instantiates all services
        SessionManager sessionManager = new SessionManager();

        //SessionController is able to get the current user and logout the current user, it cant set the user.
        sessionController = sessionManager;

        //userController is the only class able to change the current user. only used by authenication service.
        userController = sessionManager;

        accountManagementService = new AccountManagementService(sessionController);
        cartService = new CartService();
        IFileWriter jsonWriter = new JSONWriter(objectMapper);
        IFileReader jsonReader = new JSONReader(objectMapper);
        transactionViewService = new TransactionViewService();
        accountCreationService = new AccountCreationService(jsonReader, jsonWriter,sessionController);
        transactionLogService = new TransactionLogService(jsonReader, jsonWriter);
        authenticationService = new AuthenticatorService(jsonReader,userController);
        menuService = new MenuService(jsonReader,sessionController);
        loyaltyService = new LoyaltyService(sessionController, jsonReader, jsonWriter);
        checkoutService = new CheckoutService(sessionController, cartService, transactionLogService, loyaltyService);
    }


    /**
     * Method returns the IAuthenicationService instance stored in the ServiceContainer
     * This allows all controllers to access the same AuthenicationService object
     * @return AuthenicationService
     */
    public IAuthenticationService getAuthenticationService() {
        return authenticationService;
    }
    /**
     * Method returns the IAccountManagementService instance stored in the ServiceContainer
     * This allows all controllers to access the same IAccountManagementService object
     * @return IAccountManagementService
     */
    public IAccountManagementService getAccountManagementService() {
        return accountManagementService;
    }
    /**
     * Method returns the IAccountCreationService instance stored in the ServiceContainer
     * This allows all controllers to access the same IAccountCreationService object
     * @return IAccountCreationService
     */
    public IAccountCreationService getAccountCreationService() {
        return accountCreationService;
    }
    /**
     * Method returns the ICheckoutService instance stored in the ServiceContainer
     * This allows all controllers to access the same ICheckoutService object
     * @return ICheckoutService
     */
    public ICheckoutService getCheckoutService() {
        return checkoutService;
    }
    /**
     * Method returns the ITransactionLogService instance stored in the ServiceContainer
     * This allows all controllers to access the same ITransactionLogService object
     * @return ITransactionLogService
     */
    public ITransactionLogService getTransactionLogService() {
        return transactionLogService;
    }
    /**
     * Method returns the IMenuService instance stored in the ServiceContainer
     * This allows all controllers to access the same IMenuService object
     * @return IMenuService
     */
    public IMenuService getMenuService() {
        return menuService;
    }

    public ILoyaltyService getLoyaltyService(){return loyaltyService;}

    public ISessionManager getSessionController(){return sessionController;}


    public ICartService getCartService() {return cartService;}

    public ITransactionViewService getTransactionViewService() {return transactionViewService;}
}
