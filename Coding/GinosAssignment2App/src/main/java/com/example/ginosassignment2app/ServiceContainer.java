package com.example.ginosassignment2app;

import com.example.ginosassignment2app.services.*;
import com.example.ginosassignment2app.services.interfaces.*;
import com.example.ginosassignment2app.utils.IFileReader;
import com.example.ginosassignment2app.utils.IFileWriter;
import com.example.ginosassignment2app.utils.JSONReader;
import com.example.ginosassignment2app.utils.JSONWriter;
import com.fasterxml.jackson.databind.ObjectMapper;

/**...
 * This Class Holds All Services To Be Used By Controller
 */
public class ServiceContainer {


    //Declares Interface Variables for each service
    private final IAuthenticationService authenicationService;
    private final IAccountManagementService accountManagementService;
    private final IAccountCreationService accountCreationService;
    private final ICheckoutService checkoutService;
    private final ITransactionLogService transactionLogService;
    private final IMenuService menuService;

    //
    private final ObjectMapper objectMapper = new ObjectMapper();


    //Service Container Constructor
    //Instantiates all services and holds them within variables.
    public ServiceContainer() {

        accountManagementService = new AccountManagementService();
        accountCreationService = new AccountCreationService();
        checkoutService = new CheckoutService();
        IFileWriter jsonWriter = new JSONWriter(objectMapper);
        IFileReader jsonReader = new JSONReader(objectMapper);
        transactionLogService = new TransactionLogService(jsonReader, jsonWriter);
        authenicationService = new AuthenticatorService(jsonReader, jsonWriter);
        menuService = new MenuService();
    }


    /**...
     * Method returns the IAuthenicationService instance stored in the ServiceContainer
     * This allows all controllers to access the same AuthenicationService object
     * @return AuthenicationService
     */
    public IAuthenticationService getAuthenicationService() {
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
