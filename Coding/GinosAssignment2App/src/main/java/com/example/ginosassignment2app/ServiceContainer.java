package com.example.ginosassignment2app;

import com.example.ginosassignment2app.models.User;
import com.example.ginosassignment2app.services.*;
import com.example.ginosassignment2app.services.SessionManager;
import com.example.ginosassignment2app.services.interfaces.*;
import com.example.ginosassignment2app.utils.*;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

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
    private final ObservableListClearer transactionViewClearer;

    private final UserRepositiory userRepositiory;
    private final MenuRepository menuRepository;
    private final TransactionRepository transactionRepository;



    private final CashPaymentService cashPaymentService;
    private final CardPaymentService cardPaymentService;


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
        userRepositiory = new UserRepositiory(jsonReader,jsonWriter);
        menuRepository = new MenuRepository(jsonReader);
        transactionRepository = new TransactionRepository(jsonReader,jsonWriter);
        TransactionViewService transactionViewServiceMain = new TransactionViewService(transactionRepository);
        transactionViewService = transactionViewServiceMain;
        transactionViewClearer = transactionViewServiceMain;
        accountCreationService = new AccountCreationService(userRepositiory);
        transactionLogService = new TransactionLogService(transactionRepository);
        authenticationService = new AuthenticatorService(userRepositiory,userController);
        menuService = new MenuService(sessionController,menuRepository);
        loyaltyService = new LoyaltyService(sessionController, userRepositiory);
        checkoutService = new CheckoutService(sessionController, cartService, transactionLogService, loyaltyService);
        accountCreationService = new AccountCreationService(jsonReader, jsonWriter,sessionManager);
        transactionLogService = new TransactionLogService(jsonReader, jsonWriter,sessionManager);
        authenticationService = new AuthenticatorService(jsonReader,sessionManager);
        menuService = new MenuService(jsonReader,sessionManager);
        loyaltyService = new LoyaltyService(sessionManager, jsonReader, jsonWriter, transactionLogService);


        cashPaymentService = new CashPaymentService(sessionManager, cartService, transactionLogService);
        cardPaymentService = new CardPaymentService(sessionManager, cartService, transactionLogService);


        checkoutService = new CheckoutService(cashPaymentService, cardPaymentService);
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

    public List<IRepository> getRepositories(){
        return List.of(userRepositiory, menuRepository, transactionRepository);
    }
    public List<ObservableListClearer> getObservableListClearers(){
        return List.of(transactionViewClearer);
    }
}
