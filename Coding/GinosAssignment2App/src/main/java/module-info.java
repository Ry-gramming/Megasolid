module com.example.ginosassignment2app {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires jdk.jsobject;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.core;
    requires jdk.compiler;
    requires java.naming;
    requires jbcrypt;
    requires java.desktop;
    requires javafx.graphics;
    requires javafx.base;
    opens com.example.ginosassignment2app to javafx.fxml;
    exports com.example.ginosassignment2app;
    exports com.example.ginosassignment2app.controllers;
    exports com.example.ginosassignment2app.services;
    exports com.example.ginosassignment2app.models;
    exports com.example.ginosassignment2app.services.interfaces;
    opens com.example.ginosassignment2app.models to com.fasterxml.jackson.databind;
    opens com.example.ginosassignment2app.controllers to javafx.fxml;
    exports com.example.ginosassignment2app.utils;
    opens com.example.ginosassignment2app.utils to javafx.fxml;


}