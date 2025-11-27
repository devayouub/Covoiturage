package com.example.covoiturage;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        loadScene("login.fxml", "Covoiturage - Connexion", 1024, 768);
    }

    /**
     * Loads an FXML screen into the main stage.
     */
    public static void loadScene(String fxml, String title, int width, int height) {
        try {
            Parent root = FXMLLoader.load(
                    Main.class.getResource("/com/example/covoiturage/" + fxml)
            );

            Scene scene = new Scene(root, width, height);

            primaryStage.setTitle(title);
            primaryStage.setScene(scene);
            primaryStage.setResizable(false);
            primaryStage.show();

        } catch (Exception e) {
            System.out.println("❌ ERROR loading scene: " + fxml);
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
