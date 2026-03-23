package com.example.ginosassignment2app.services;

import com.example.ginosassignment2app.models.Product;
import com.example.ginosassignment2app.repos.MenuRepo;
import com.example.ginosassignment2app.services.interfaces.IMenuService;
import com.example.ginosassignment2app.utils.IFileReader;

public class MenuService implements IMenuService {
    ///  This class will contain logic for MenuActions
    /// Class will be used by the MenuController

    /// KORBEN

    public MenuService(IFileReader fileReader){
        MenuRepo menuRepo = new MenuRepo(fileReader);
    }

}
