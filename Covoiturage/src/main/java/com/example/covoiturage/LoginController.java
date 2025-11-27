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

import java.io.IOException;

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

    private void switchToPage(String fxmlFileName, String title) {
        try {
            // Get the FXML file as a resource URL
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/covoiturage/" + fxmlFileName));
            Parent root = loader.load();

            // Get current stage
            Stage stage = (Stage) emailField.getScene().getWindow(); // or any node from current scene
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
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
        switchToPage("ProfilePassenger.fxml", "Tableau de bord Passenger");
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