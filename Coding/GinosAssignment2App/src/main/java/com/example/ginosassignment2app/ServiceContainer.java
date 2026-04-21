package com.example.ginosassignment2app;

import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.models.Transaction;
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
    /**
     * The IAuthenticationService object to be used by controllers and services
     */
    private final IAuthenticationService authenticationService;
    /**
     * The IAccountManagementService object to be used by controllers and services
     */
    private final IAccountManagementService accountManagementService;
    /**
     * The IAccountCreationService object to be used by controllers and services
     */
    private final IAccountCreationService accountCreationService;
    /**
     * The ICheckoutService object to be used by controllers and services
     */
    private final ICheckoutService checkoutService;
    /**
     * The ITransactionLogService object to be used by controllers and services
     */
    private final ITransactionLogService transactionLogService;
    /**
     * The IMenuService object to be used by controllers and services
     */
    private final IMenuService menuService;
    /**
     * The ILoyaltyService object to be used by controllers and services
     */
    private final ILoyaltyService loyaltyService;
    /**
     * The ISessionManager object to be used by controllers and services
     */
    private final ISessionManager sessionController;
    /**
     * The IUserController object to be used by controllers and services
     */
    private final IUserController userController;
    /**
     * The ICartService object to be used by controllers and services
     */
    private final ICartService cartService;
    /**
     * The ITransactionViewService object to be used by controllers and services
     */
    private final ITransactionViewService transactionViewService;
    /**
     * The ObservableListClearer object to be used by controllers and services
     */
    private final ObservableListClearer transactionViewClearer;

    /**
     * The IUserRepo object to be used by controllers and services
     */
    private final IUserRepo userRepository;
    /**
     * The IRepository object to be used by controllers and services
     */
    private final IRepository<Product> menuRepository;
    /**
     * The IWritableRepo object to be used by controllers and services
     */
    private final IWritableRepo<Transaction> transactionRepository;


    /**
     * The CashPaymentService object to be used by controllers and services
     */
    private final CashPaymentService cashPaymentService;
    /**
     * The CardPaymentService object to be used by controllers and services
     */
    private final CardPaymentService cardPaymentService;


    /**
     * The ObjectMapper object to be used by file readers and writers
     */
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

        cartService = new CartService();
        IFileWriter jsonWriter = new JSONWriter(objectMapper);
        IFileReader jsonReader = new JSONReader(objectMapper);
        userRepository = new UserRepositiory(jsonReader,jsonWriter);
        menuRepository = new MenuRepository(jsonReader);
        transactionRepository = new TransactionRepository(jsonReader,jsonWriter);
        accountManagementService = new AccountManagementService(sessionController, userRepository);
        TransactionViewService transactionViewServiceMain = new TransactionViewService(transactionRepository);
        transactionViewService = transactionViewServiceMain;
        transactionViewClearer = transactionViewServiceMain;
        accountCreationService = new AccountCreationService(userRepository);
        transactionLogService = new TransactionLogService(transactionRepository);
        authenticationService = new AuthenticatorService(userRepository,userController);
        menuService = new MenuService(menuRepository);
        loyaltyService = new LoyaltyService(sessionController,transactionRepository, userRepository);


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

    /**
     * Method returns the ILoyaltyService instance stored in the ServiceContainer
     * @return ILoyaltyService
     */
    public ILoyaltyService getLoyaltyService(){return loyaltyService;}

    /**
     * Method returns the ISessionManager instance stored in the ServiceContainer
     * @return ISessionManager
     */
    public ISessionManager getSessionController(){return sessionController;}

    /**
     * Method returns the IUserController instance stored in the ServiceContainer
     * @return IUserController
     */
    public ICartService getCartService() {return cartService;}

    /**
     * Method returns the ITransactionViewService instance stored in the ServiceContainer
     * @return ITransactionViewService
     */
    public ITransactionViewService getTransactionViewService() {return transactionViewService;}

    /**
     * Method returns the list of repositories
     * @return List<IRepository>
     */
    public List<IRepository> getRepositories(){
        return List.of(userRepository, menuRepository, transactionRepository);
    }

    /**
     * Method returns the list of observable list clearers
     * @return List<ObservableListClearer>
     */
    public List<ObservableListClearer> getObservableListClearers(){
        return List.of(transactionViewClearer);
    }
}
