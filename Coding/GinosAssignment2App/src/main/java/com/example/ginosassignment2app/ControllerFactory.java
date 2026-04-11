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


    /**
     * This method defines a constructor for all ControllerClasses
     * The constructor takes a service container parameter
     * This allows all services to use the same service container instance.
     */
    @Override
    public Object call(Class<?> controllerType)
    {
        if (controllerType == AccountCreationController.class) return new AccountCreationController(serviceContainer.getAccountCreationService());
        if (controllerType == AccountManagementController.class) return new AccountManagementController(serviceContainer.getAccountManagementService(), serviceContainer.getLoyaltyService(),serviceContainer.getSessionController());
        if (controllerType == CheckoutController.class) return new CheckoutController(serviceContainer.getCheckoutService(), serviceContainer.getCartService());
        if (controllerType == AdminHomeController.class) return new AdminHomeController(serviceContainer.getSessionController());
        if (controllerType == CustomerHomeController.class) return new CustomerHomeController(serviceContainer.getSessionController());
        if (controllerType == LoginController.class) return new LoginController(serviceContainer.getAuthenticationService(),serviceContainer.getSessionController());
        if (controllerType == MenuController.class) return new MenuController(serviceContainer.getMenuService(),serviceContainer.getCartService());
        if (controllerType == WelcomeController.class) return  new WelcomeController();
        if (controllerType == TransactionViewController.class) return new TransactionViewController(serviceContainer.getTransactionLogService(),serviceContainer.getSessionController(), serviceContainer.getTransactionViewService());
        if (controllerType == MenuBarController.class) return new MenuBarController(serviceContainer.getSessionController());
        if (controllerType == CartController.class) return new CartController(serviceContainer.getCartService());

        throw new RuntimeException("No Controller found for " + controllerType.getName());
    }
}
