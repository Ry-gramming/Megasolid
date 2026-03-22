package com.example.ginosassignment2app;

import com.example.ginosassignment2app.controllers.*;
import javafx.util.Callback;


public class ControllerFactory implements Callback<Class<?>,Object> {

    private final ServiceContainer serviceContainer;

    public ControllerFactory() {
        this.serviceContainer = new ServiceContainer();
    }


    /**...
     * This method creates a customer for each controller
     */
    @Override
    public Object call(Class<?> controllerType)
    {
        if (controllerType == AccountCreationController.class) return new AccountCreationController(serviceContainer);
        if (controllerType == AccountManagementController.class) return new AccountManagementController(serviceContainer);
        if (controllerType == CheckoutController.class) return new CheckoutController(serviceContainer);
        if (controllerType == AdminHomeController.class) return new AdminHomeController(serviceContainer);
        if (controllerType == CustomerHomeController.class) return new CustomerHomeController(serviceContainer);
        if (controllerType == LoginController.class) return new LoginController(serviceContainer);
        if (controllerType == MenuController.class) return new MenuController(serviceContainer);
        if (controllerType == WelcomeController.class) return  new WelcomeController(serviceContainer);
        if (controllerType == TransactionViewController.class) return new TransactionViewController(serviceContainer);


        return null;
    }

    private ServiceContainer getServiceContainer()
    {
        return new ServiceContainer();
    }
}
