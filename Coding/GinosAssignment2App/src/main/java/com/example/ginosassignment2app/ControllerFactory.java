package com.example.ginosassignment2app;

import com.example.ginosassignment2app.controllers.*;
import javafx.util.Callback;

/**
 * This class is used to create the controller objects for the application.
 * The class implements javaFX callback interface and is used in the setControllerFactory method of the SceneManager Class
 * @see SceneManager
 * @see Callback
 */
public class ControllerFactory implements Callback<Class<?>,Object> {

    /// This callback interface is required for the use of the setControlLerFactory Method

    /**
     * This is the service container object that is used by all controllers.
     */
    private final ServiceContainer serviceContainer;

    /**
     * This constructor instantiates the service container object for use by all controllers.
     */
    public ControllerFactory(ServiceContainer pServiceContainer) {
        this.serviceContainer = pServiceContainer;
    }


    /**
     * The account management controller to be used by across the application.
     * @see AccountManagementController
     */
    private AccountManagementController accountManagementController;
    /**
     * The menu controller to be used by across the application.
     * @see MenuController
     */
    private MenuController menuController;
    /**
     * The cart controller to be used by across the application.
     * @see CartController
     */
    private CartController cartController;
    /**
     * The checkout controller to be used by across the application.
     * @see CheckoutController
     */
    private CheckoutController checkoutController;
    /**
     * The customer home controller to be used by across the application.
     * @see CustomerHomeController
     */
    private CustomerHomeController customerHomeController;
    /**
     * The admin home controller to be used by across the application.
     * @see AdminHomeController
     */
    private AdminHomeController adminHomeController;
    /**
     * The login controller to be used by across the application.
     * @see LoginController
     */
    private LoginController loginController;
    /**
     * The welcome controller to be used by across the application.
     * @see WelcomeController
     */
    private WelcomeController welcomeController;
    /**
     * The transaction view controller to be used by across the application.
     * @see TransactionViewController
     */
    private TransactionViewController transactionViewController;
    /**
     * The menu bar controller to be used by across the application.
     * @see MenuBarController
     */
    private MenuBarController menuBarController;
    /**
     * The account creation controller to be used by across the application.
     * @see AccountCreationController
     */
    private AccountCreationController accountCreationController;



    /**
     * This method defines a constructor for all ControllerClasses
     * The constructor takes a service container parameter
     * This allows all services to use the same service container instances allowing for use of dependency injection
     */
    @Override
    public Object call(Class<?> controllerType)
    {
        /// Resourced used for creation of the controller factory by (Ryan C. (2019) https://stackoverflow.com/questions/56117723/javafx-need-help-understanding-setcontrollerfactory
        /// Mortensen,T.(2025) https://youtu.be/_vEapBhebPs

        if (controllerType == AccountCreationController.class) {
            if (accountCreationController == null){
                accountCreationController = new AccountCreationController(serviceContainer.getAccountCreationService());
            }
            return accountCreationController;
        }
        if (controllerType == AccountManagementController.class) {
            if (accountManagementController == null){
                accountManagementController = new AccountManagementController(serviceContainer.getAccountManagementService(), serviceContainer.getLoyaltyService(),serviceContainer.getSessionController(), serviceContainer.getCartService());
            }
            return accountManagementController;
        }
        if (controllerType == MenuController.class) {
            if (menuController == null){
                menuController = new MenuController(serviceContainer.getMenuService(),serviceContainer.getCartService());
            }
            return menuController;
        }
        if (controllerType == CartController.class) {
            if (cartController == null){
                cartController = new CartController(serviceContainer.getCartService());
            }
            return cartController;
        }
        if (controllerType == CheckoutController.class) {
            if (checkoutController == null){
                checkoutController = new CheckoutController(serviceContainer.getCheckoutService(), serviceContainer.getCartService(), serviceContainer.getLoyaltyService());
            }
            return checkoutController;
        }
        if (controllerType == CustomerHomeController.class) {
            if (customerHomeController == null){
                customerHomeController = new CustomerHomeController(serviceContainer.getSessionController(), serviceContainer.getCartService());
            }
            return customerHomeController;
        }
        if (controllerType == AdminHomeController.class) {
            if (adminHomeController == null){
                adminHomeController = new AdminHomeController(serviceContainer.getSessionController());
            }
            return adminHomeController;
        }
        if (controllerType == LoginController.class) {
            if (loginController == null){
                loginController = new LoginController(serviceContainer.getAuthenticationService(),serviceContainer.getSessionController());
            }
            return loginController;
        }
        if (controllerType == WelcomeController.class) {
            if (welcomeController == null){
                welcomeController = new WelcomeController();
            }
            return welcomeController;
        }
        if (controllerType == TransactionViewController.class) {
            if (transactionViewController == null){
                transactionViewController = new TransactionViewController(serviceContainer.getSessionController(),serviceContainer.getTransactionViewService());
            }
            return transactionViewController;
        }
        if (controllerType == MenuBarController.class) {
            if (menuBarController == null){
                menuBarController = new MenuBarController(serviceContainer.getSessionController(), serviceContainer.getCartService());
            }
            return menuBarController;
        }



         ///OLD CONTROLLER FACTORY CAUSED NEW INSTANCES OF EACH CONTROLLER EVERY SCENE CHANGE


//        if (controllerType == AccountManagementController.class) return new AccountManagementController(serviceContainer.getAccountManagementService(), serviceContainer.getLoyaltyService(),serviceContainer.getSessionController());
//        if (controllerType == CheckoutController.class) return new CheckoutController(serviceContainer.getCheckoutService(), serviceContainer.getCartService());
//        if (controllerType == AdminHomeController.class) return new AdminHomeController(serviceContainer.getSessionController());
//        if (controllerType == CustomerHomeController.class) return new CustomerHomeController(serviceContainer.getSessionController());
//        if (controllerType == LoginController.class) return new LoginController(serviceContainer.getAuthenticationService(),serviceContainer.getSessionController());
//        if (controllerType == MenuController.class) return new MenuController(serviceContainer.getMenuService(),serviceContainer.getCartService());
//        if (controllerType == WelcomeController.class) return  new WelcomeController();
//        if (controllerType == TransactionViewController.class) return new TransactionViewController(serviceContainer.getTransactionLogService(),serviceContainer.getSessionController(), serviceContainer.getTransactionViewService());
//        if (controllerType == MenuBarController.class) return new MenuBarController(serviceContainer.getSessionController());
//        if (controllerType == CartController.class) return new CartController(serviceContainer.getCartService());

        throw new RuntimeException("No Controller found for " + controllerType.getName());
    }
}
