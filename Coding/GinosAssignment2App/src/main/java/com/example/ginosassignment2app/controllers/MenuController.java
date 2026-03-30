package com.example.ginosassignment2app.controllers;

import com.example.ginosassignment2app.App;
import com.example.ginosassignment2app.ServiceContainer;
import com.example.ginosassignment2app.models.Addition;
import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.services.interfaces.ICartService;
import com.example.ginosassignment2app.services.interfaces.IMenuService;
import com.example.ginosassignment2app.services.interfaces.ISessionManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

public class MenuController {
    ///KORBEN
    IMenuService menuService;

    //cartService accessed here so items can be added to the cart from the menu
    ICartService cartService;
    private ISessionManager sessionManager;

    public MenuController(IMenuService pMenuService, ISessionManager pSessionManager, ICartService pCartService) {
        this.menuService = pMenuService;
        this.sessionManager = pSessionManager;
        this.cartService = pCartService;
    }

    @FXML
    private ListView<Product> productListView;

    @FXML
    private Label nameLabel;

    @FXML
    private Label priceLabel;

    @FXML
    private Label descriptionLabel;

    @FXML
    private VBox additionsBox;

    @FXML
    private Button addToCartButton;

    @FXML
    public void initialize(){
        //load all products into the ListView
        //list view help from: https://examples.javacodegeeks.com/java-development/desktop-java/javafx/listview-javafx/javafx-listview-example.
        productListView.getItems().addAll(menuService.getAllProducts());

        //listener added to look for any selection changes into the listView
        productListView.getSelectionModel().selectedItemProperty().addListener((obs, oldItem, newValue) -> showProductDetails(newValue));


        addToCartButton.setOnAction(event -> {
            Product selectedProduct = productListView.getSelectionModel().getSelectedItem();
            if(selectedProduct != null){
                cartService.add(selectedProduct);
            }
        });
    }
    //updates the details panel to show name, cost, description and add-ons for selected item
    private void showProductDetails(Product product){
        if(product == null){
            return;
        }
        nameLabel.setText(product.getProductName());
        priceLabel.setText("£" + product.getCostGBP());
        descriptionLabel.setText(product.getProductDescription());

        additionsBox.getChildren().clear();

        //WILL ALSO CHANGE THIS SO YOU CAN ACTUALLY ADD ADDITIONS ONTO YOUR CART, CURRENTLY JUST DISPLAYS THE PRICES IN DESCRIPTION BUT CANT SELECT.
        if (product.getAdditions() != null) {
            for(Addition addition : product.getAdditions()){
                Label addLabel = new Label(addition.getAdditionName() + " (+£" +addition.getAdditionCost() + ")");
                additionsBox.getChildren().add(addLabel);

            }
        }
    }
    @FXML
    private void goToCart(){
        App.changeScene("/com/example/ginosassignment2app/FXML/cart.fxml");

    }

}
