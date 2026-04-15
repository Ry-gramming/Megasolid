package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Product;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class MenuRepository implements IRepository {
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
        }catch (IOException e){
            e.printStackTrace();
            products = List.of();
        }
    }

    public List<Product> getProducts(){
        return products;
    }

    @Override
    public void clearMemory() {
        products = null;
    }
}
