module com.example.ginosassignment2app {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.ginosassignment2app to javafx.fxml;
    exports com.example.ginosassignment2app;
    exports com.example.ginosassignment2app.controllers;
    opens com.example.ginosassignment2app.controllers to javafx.fxml;
}