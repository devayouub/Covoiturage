package com.example.covoiturage;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import java.io.IOException;

public class DashboardConducteurController {

    @FXML
    private Button profileButton;
    @FXML
    private Button settingButton;

    @FXML
    private void handleProfileButton(ActionEvent event) {
        try {
            // Charger le FXML du profil
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/covoiturage/ProfileConducteur.fxml"));
            Parent root = loader.load();

            // Obtenir la scène actuelle
            Scene currentScene = profileButton.getScene();

            // Remplacer le contenu de la scène
            currentScene.setRoot(root);

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erreur lors du chargement de la page de profil");
        }
    }

    @FXML
    private void handleSettingButton(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/covoiturage/settings.fxml"));
            Parent root = loader.load();

            Scene currentScene = settingButton.getScene();

            currentScene.setRoot(root);

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erreur lors du chargement de la page de profil");
        }
    }
}