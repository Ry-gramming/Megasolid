package com.example.ginosassignment2app;

import com.example.ginosassignment2app.controllers.*;
import javafx.util.Callback;


public class ControllerFactory implements Callback<Class<?>,Object> {

    private final ServiceContainer serviceContainer;

    /**...
     * This constructor instantiates the service container object for use by all controllers.
     */
    public ControllerFactory() {
        this.serviceContainer = new ServiceContainer();
    }


    /**...
     * This method defines a constructor for all ControllerClasses
     * The constructor takes a service container parameter
     * This allows all services to use the same service container instance.
     */
    @Override
    public Object call(Class<?> controllerType)
    {
        if (controllerType == AccountCreationController.class) return new AccountCreationController(serviceContainer.getAccountCreationService());
        if (controllerType == AccountManagementController.class) return new AccountManagementController(serviceContainer.getAccountManagementService(), serviceContainer.getLoyaltyService());
        if (controllerType == CheckoutController.class) return new CheckoutController(serviceContainer);
        if (controllerType == AdminHomeController.class) return new AdminHomeController(serviceContainer);
        if (controllerType == CustomerHomeController.class) return new CustomerHomeController(serviceContainer);
        if (controllerType == LoginController.class) return new LoginController(serviceContainer.getAuthenticationService());
        if (controllerType == MenuController.class) return new MenuController(serviceContainer.getMenuService());
        if (controllerType == WelcomeController.class) return  new WelcomeController(serviceContainer);
        if (controllerType == TransactionViewController.class) return new TransactionViewController(serviceContainer.getTransactionLogService());


        return null;
    }

    private ServiceContainer getServiceContainer()
    {
        return new ServiceContainer();
    }
}
