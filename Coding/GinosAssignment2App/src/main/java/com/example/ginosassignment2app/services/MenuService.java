package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.interfaces.IMenuService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import com.example.ginosassignment2app.utils.IRepository;
import com.example.ginosassignment2app.utils.MenuRepository;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * This class contains all logic used for the product menu
 */
public class MenuService implements IMenuService {
    ///  This class will contain logic for MenuActions
    /// Class will be used by the MenuController
    ///
    /// KORBEN
    ///
    /// ALL CART RELATED CODE WITHIN THIS CLASS WILL BE CHANGED. I WILL MAKE A SEPERATE CART PAGE TO DISPLAY THE CART AND THEN TO REDIRECT TO CHECKOUT
    /// CURRENT CART DOESNT ACTUALLY DISPLAY ANYWHERE

    private final IRepository<Product> menuRepository;

    private List<Product> products;
    final File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Products.JSON");


    public MenuService(IRepository<Product> menuRepository) {
        this.menuRepository = menuRepository;
        loadProducts();
    }

    /**
     * Loads all products from the repository into memory
     * If loading fails, an empty list is used as a fallback to prevent any errors
     */
    //IFileReader interface loads the JSON file
    private void loadProducts(){
        try{
            //uses interface method to convert the JSON into project objects
            products = menuRepository.getAll();
        } catch(Exception e){
            //print errors if reading fails
            e.printStackTrace();
            //fallback to empty list to prevent any null pointer exceptions
            products = List.of();
        }
    }

    /**
     * Returns all products available on the menu
     * @return - a list of product objects from the repository
     */
    //return all products from the JSON file into the product list
    @Override
    public List<Product> getAllProducts()
    {
        return products;
    }




}
