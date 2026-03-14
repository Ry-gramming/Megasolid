package com.example.ginosassignment2app;

import com.example.ginosassignment2app.services.*;
import com.example.ginosassignment2app.services.interfaces.*;
import com.fasterxml.jackson.databind.ObjectMapper;

/**...
 * This Class Holds All Services To Be Used By Controller
 */
public class ServiceContainer {


    //Declares Interface Variables for each service
    private IAuthenicationService authenicationService;
    private IAccountManagementService accountManagementService;
    private IAccountCreationService accountCreationService;
    private ICheckoutService checkoutService;
    private ITransactionLogService transactionLogService;
    private IMenuService menuService;

    private ObjectMapper objectMapper;


    //Service Container Constructor
    //Instansiates all services and holds them within variables.
    public ServiceContainer() {
        authenicationService = new AuthenicatorService();
        accountManagementService = new AccountManagementService();
        accountCreationService = new AccountCreationService();
        checkoutService = new CheckoutService();
        transactionLogService = new TransactionLogService(objectMapper);
        menuService = new MenuService();

        objectMapper = new ObjectMapper();
    }


    /**...
     * Method returns the IAuthenicationService instance stored in the ServiceContainer
     * This allows all controllers to access the same AuthenicationService object
     * @return AuthenicationService
     */
    public IAuthenicationService getAuthenicationService() {
        return authenicationService;
    }
    /**...
     * Method returns the IAccountManagementService instance stored in the ServiceContainer
     * This allows all controllers to access the same IAccountManagementService object
     * @return IAccountManagementService
     */
    public IAccountManagementService getAccountManagementService() {
        return accountManagementService;
    }
    /**...
     * Method returns the IAccountCreationService instance stored in the ServiceContainer
     * This allows all controllers to access the same IAccountCreationService object
     * @return IAccountCreationService
     */
    public IAccountCreationService getAccountCreationService() {
        return accountCreationService;
    }
    /**...
     * Method returns the ICheckoutService instance stored in the ServiceContainer
     * This allows all controllers to access the same ICheckoutService object
     * @return ICheckoutService
     */
    public ICheckoutService getCheckoutService() {
        return checkoutService;
    }
    /**...
     * Method returns the ITransactionLogService instance stored in the ServiceContainer
     * This allows all controllers to access the same ITransactionLogService object
     * @return ITransactionLogService
     */
    public ITransactionLogService getTransactionLogService() {
        return transactionLogService;
    }
    /**...
     * Method returns the IMenuService instance stored in the ServiceContainer
     * This allows all controllers to access the same IMenuService object
     * @return IMenuService
     */
    public IMenuService getMenuService() {
        return menuService;
    }

    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }

}
