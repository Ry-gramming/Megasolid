package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.Addition;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.interfaces.IMenuService;
import com.example.ginosassignment2app.utils.IFileReader;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MenuService implements IMenuService {
    ///  This class will contain logic for MenuActions
    /// Class will be used by the MenuController

    /// KORBEN
    ///
    /// ALL CART RELATED CODE WITHIN THIS CLASS WILL BE CHANGED. I WILL MAKE A SEPERATE CART  PAGE TO DISPLAY THE CART AND THEN TO REDIRECT TO CHECKOUT
    /// CURRENT CART CART DOESNT ACTUALLY DISPLAY ANYWHERE

    private final IFileReader fileReader;

    //Jackson object used to convert the JSON into java objects
    private final ObjectMapper mapper = new ObjectMapper();

    private List<Product> products;
    private List<Product> cart = new ArrayList<>();
    final File file = new File("Coding/GinosAssignment2App/src/main/resources/Datastores/Products.JSON");


    public MenuService(IFileReader fileReader) {
        this.fileReader = fileReader;
        loadProductsFromFile();
    }

    //IFileReader interface loads the JSON file
    private void loadProductsFromFile(){
        try{
            //uses interface method to convert the JSON into project objects
            products = fileReader.convertCurrentFile(Product.class, file);
        } catch(IOException e){
            //print errors if reading fails
            e.printStackTrace();
            //fallback to empty list to prevent any null pointer exceptions
            products = List.of();
        }
    }
    //return all products from the JSON file into the product list
    @Override
    public List<Product> getAllProducts(){
        return products;
    }
    //add products to the cart
    public void addToCart(Product product){
        if (product!=null){ //product must exist to be added to cart
            cart.add(product);
        }
    }
    //return all items in cart
    public List<Product> getCart(){
        return cart;
    }

    //calculates the total cost of the cart / CURRENTLY NOT DISPLAYED
    public float getCartTotal(){
        float total=0;
        for(Product product:cart){
            float productTotal = product.getCostGBP();
            if(product.getAdditions()!=null){
                for(Addition add :product.getAdditions()){
                    productTotal += add.getAdditionCost();
                }
            }
            total += productTotal;
        }
        return total;
    }

}
