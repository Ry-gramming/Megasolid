package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.models.Transaction;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * This class handles the retrieval of products from the JSON file
 *
 */
public class MenuRepository implements IRepository<Product> {
    /**
     * The file reader object from the service container
     */
    private final IFileReader fileReader;
    /**
     * The file object for the products JSON file
     */
    private final File file = new File(GlobalValues.PRODUCT_JSON);
    /**
     * The list of products
     */
    private List<Product> products;

    /**
     * Constructor for MenuRepository
     * @param fileReader - The file reader object from the service container
     */
    public MenuRepository(IFileReader fileReader) {
        this.fileReader = fileReader;
        populateProducts();
    }

    /**
     * Populates the products list from the JSON file
     * Throws an exception if the file cannot be read
     */
    private void populateProducts(){
        try {
            products = fileReader.convertCurrentFile(Product.class, file);
            if(products == null){
                products = List.of();
            }
        }catch (IOException e){
            throw new RuntimeException("Unable to read products from file",e);
        }
    }

    /**
     * Returns the list of products
     * @return - The list of products
     */
    @Override
    public List<Product> getAll(){
        return products;
    }

    /**
     * Clears the products list from memory;=
     */
    @Override
    public void clearMemory() {
        products = null;
    }
}
