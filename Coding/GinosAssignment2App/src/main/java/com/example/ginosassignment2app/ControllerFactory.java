package com.example.ginosassignment2app;

import com.example.ginosassignment2app.controllers.*;
import javafx.util.Callback;


public class ControllerFactory implements Callback<Class<?>,Object> {

    private final ServiceContainer serviceContainer;

    /**
     * This constructor instantiates the service container object for use by all controllers.
     */
    public ControllerFactory(ServiceContainer pServiceContainer) {
        this.serviceContainer = pServiceContainer;
    }



    private AccountManagementController accountManagementController;
    private MenuController menuController;
    private CartController cartController;
    private CheckoutController checkoutController;
    private CustomerHomeController customerHomeController;
    private AdminHomeController adminHomeController;
    private LoginController loginController;
    private WelcomeController welcomeController;
    private TransactionViewController transactionViewController;
    private MenuBarController menuBarController;
    private AccountCreationController accountCreationController;



    /**
     * This method defines a constructor for all ControllerClasses
     * The constructor takes a service container parameter
     * This allows all services to use the same service container instance.
     */
    @Override
    public Object call(Class<?> controllerType)
    {
        if (controllerType == AccountCreationController.class) {
            if (accountCreationController == null){
                accountCreationController = new AccountCreationController(serviceContainer.getAccountCreationService());
            }
            return accountCreationController;
        }
        if (controllerType == AccountManagementController.class) {
            if (accountManagementController == null){
                accountManagementController = new AccountManagementController(serviceContainer.getAccountManagementService(), serviceContainer.getLoyaltyService(),serviceContainer.getSessionController());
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
                checkoutController = new CheckoutController(serviceContainer.getCheckoutService(), serviceContainer.getCartService());
            }
            return checkoutController;
        }
        if (controllerType == CustomerHomeController.class) {
            if (customerHomeController == null){
                customerHomeController = new CustomerHomeController(serviceContainer.getSessionController());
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
                transactionViewController = new TransactionViewController(serviceContainer.getTransactionLogService(),serviceContainer.getSessionController(), serviceContainer.getTransactionViewService());
            }
            return transactionViewController;
        }
        if (controllerType == MenuBarController.class) {
            if (menuBarController == null){
                menuBarController = new MenuBarController(serviceContainer.getSessionController());
            }
            return menuBarController;
        }


        /**
         * OLD CONTROLLER FACTORY CAUSED NEW INSTANCES OF EACH CONTROLLER EVERY SCENE CHANGE
         */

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
