package com.example.covoiturage;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;

import java.io.IOException;

public class ProfileConducteurController {

    @FXML
    private Button dashboardButton;
    @FXML
    private Button settingButton;


    @FXML
    private void handleDashboardButton(ActionEvent event) {
        try {
            // Charger le FXML du profil
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/covoiturage/DashboardConducteur.fxml"));
            Parent root = loader.load();

            Scene currentScene = dashboardButton.getScene();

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
