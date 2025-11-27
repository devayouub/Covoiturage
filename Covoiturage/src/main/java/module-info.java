module com.example.covoiturage {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires javafx.graphics;


    opens com.example.covoiturage to javafx.fxml;
    exports com.example.covoiturage;
}