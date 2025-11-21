package com.example.covoiturage;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Button loginButton;

    @FXML
    private Button driverButton;

    @FXML
    private Button passengerButton;

    @FXML
    private Hyperlink signupLink;

    @FXML
    public void initialize() {
        // Initialisation si nécessaire
        System.out.println("Login controller initialized");
    }

    private void switchToPage(String fxmlFile, String title) {
        try {
            // Récupérer la scène actuelle
            Stage stage = (Stage) emailField.getScene().getWindow();

            // Charger la nouvelle page FXML
            Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));

            // Créer une nouvelle scène
            Scene scene = new Scene(root);

            // Changer la scène
            stage.setScene(scene);
            stage.setTitle(title);
            stage.centerOnScreen();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de charger la page: " + fxmlFile);
        }
    }

    @FXML
    private void handleLogin() {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs.");
            return;
        }

        // Logique de connexion générale
        System.out.println("Connexion générale - Email: " + email);
        // Ici vous ajouterez votre logique d'authentification
    }

    @FXML
    private void handleDriverLogin() {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs.");
            return;
        }
        switchToPage("DashboardConducteur.fxml", "Tableau de bord Conducteur");

        // Logique de connexion conducteur
        System.out.println("Connexion Conducteur - Email: " + email);
        // Ici vous ajouterez votre logique d'authentification conducteur
    }

    @FXML
    private void handlePassengerLogin() {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs.");
            return;
        }

        // Logique de connexion passager
        System.out.println("Connexion Passager - Email: " + email);
        // Ici vous ajouterez votre logique d'authentification passager
    }

    @FXML
    private void handleSignup() {
        // Logique pour rediriger vers la page d'inscription
        System.out.println("Redirection vers la page d'inscription");
        // Ici vous changerez la scène pour aller vers l'inscription
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}