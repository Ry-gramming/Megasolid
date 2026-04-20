package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.models.Transaction;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class MenuRepository implements IRepository<Product> {
    private final IFileReader fileReader;
    private final File file = new File(GlobalValues.PRODUCT_JSON);
    private List<Product> products;

    public MenuRepository(IFileReader fileReader) {
        this.fileReader = fileReader;
        populateProducts();
    }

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

    @Override
    public List<Product> getAll(){
        return products;
    }

    @Override
    public void clearMemory() {
        products = null;
    }
}
