package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.SceneManager;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.IMenuService;
import com.example.ginosassignment2app.utils.ObservableListClearer;
import com.example.ginosassignment2app.utils.GlobalValues;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;

import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

import java.io.IOException;

/**
 * This class handles all interactions between the user and MenuView to services (buisness logic).
 */
public class MenuController {
    ///KORBEN
    private IMenuService menuService;
    private ICartService cartService;
    private ProductController productController;
    private final SceneManager sceneManager = App.getSceneManager();


    public MenuController(IMenuService pMenuService, ICartService pCartService) {
        this.menuService = pMenuService;
        this.cartService = pCartService;

    }

    @FXML
    private ListView<Product> productListView;

    @FXML
    private VBox productDetailsBox;


    @FXML
    public void initialize(){
        //load all products into the ListView
        //list view help from: https://examples.javacodegeeks.com/java-development/desktop-java/javafx/listview-javafx/javafx-listview-example.
        productListView.getItems().addAll(menuService.getAllProducts());

        //listener added to look for any selection changes into the listView
        productListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> showProductDetails(newValue));

        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource(GlobalValues.PRODUCT_DETAIL_FXML));
            productController = new ProductController(cartService);
            loader.setController(productController);

            Node productDetails = loader.load();

            productDetailsBox.getChildren().add(productDetails);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    //updates the details panel to show name, cost, description and add-ons for selected item
    private void showProductDetails(Product product){
        productController.setProduct(product);
    }
    @FXML
    private void goToCart(){

    }

}
