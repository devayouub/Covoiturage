package com.example.covoiturage;

import Classes.Trajets;
import javafx.animation.FadeTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PassengerDashboardController {

    @FXML
    private Button RechercherButton;

    @FXML
    private ChoiceBox<String> departField;

    @FXML
    private ChoiceBox<String> destinationField;

    @FXML
    private DatePicker datePicker;
    @FXML
    private VBox trajetsContainer;   // animated results

    // Fake data (in real case you fetch from DB/service)
    private final List<Trajets> allTrajets = new ArrayList<>();

    @FXML
    public void initialize() {
        // Temporary data for demo
        allTrajets.add(new Trajets("Oran", "Alger", LocalDate.now(), "Ahmed", 800, 2));
        allTrajets.add(new Trajets("Oran", "Alger", LocalDate.now().plusDays(1), "Karim", 700, 3));
        allTrajets.add(new Trajets("Alger", "Constantine", LocalDate.now(), "Yassine", 1200, 1));

        // Fill the departField ChoiceBox with unique departure cities
        List<String> departOptions = allTrajets.stream()
                .map(Trajets::getDepart)
                .distinct()
                .sorted()
                .toList();
        departField.getItems().addAll(departOptions);

        // Fill the destinationField ChoiceBox with unique destination cities
        List<String> destinationOptions = allTrajets.stream()
                .map(Trajets::getDestination)
                .distinct()
                .sorted()
                .toList();
        destinationField.getItems().addAll(destinationOptions);

        // Hide the results container initially
        trajetsContainer.setVisible(true);
    }


    @FXML
    private void handleRechercherButton() {

        String depart = departField.getValue();
        String destination = destinationField.getValue();
        LocalDate date = datePicker.getValue();

        // Prevent null/empty values
        if (depart.isEmpty() || destination.isEmpty() || date == null) {
            return; // you can also show an alert
        }

        // Filter trajets
        List<Trajets> results = allTrajets.stream()
                .filter(t -> t.getDepart().equalsIgnoreCase(depart))
                .filter(t -> t.getDestination().equalsIgnoreCase(destination))
                .filter(t -> t.getDate().isEqual(date))
                .collect(Collectors.toList());

        // Display with animation
        showAnimatedResults(results);
    }

    // ---------------------------------------
    // ANIMATED DISPLAY
    // ---------------------------------------
    private void showAnimatedResults(List<Trajets> trajets) {

        trajetsContainer.getChildren().clear();

        if (trajets.isEmpty()) {
            trajetsContainer.setVisible(true); // hide if no results
            return;
        }

        // Show the container
        trajetsContainer.setVisible(true);

        for (Trajets t : trajets) {

            VBox card = createTrajetCard(t);
            card.setOpacity(0); // start invisible

            trajetsContainer.getChildren().add(card);

            // Fade-in animation
            FadeTransition ft = new FadeTransition(Duration.millis(400), card);
            ft.setFromValue(0);
            ft.setToValue(1);
            ft.play();
        }
    }

    // ---------------------------------------
    // UI CARD TEMPLATE (like the ones in your screenshot)
    // ---------------------------------------
    private VBox createTrajetCard(Trajets t) {

        VBox box = new VBox(6);
        box.setStyle("-fx-background-color: #ffffff; -fx-padding:15; "
                + "-fx-background-radius:10; "
                + "-fx-effect:dropshadow(three-pass-box, rgba(0,0,0,0.1), 5,0,0,2);");

        HBox h1 = new HBox(5);
        h1.getChildren().addAll(
                new Label(t.getDepart() + " → " + t.getDestination()),
                new Label("• " + t.getDate().toString())
        );

        HBox h2 = new HBox(5);
        h2.getChildren().addAll(
                new Label(t.getDriverName()),
                new Label("⭐ " + t.getRating())
        );

        Label price = new Label(t.getPrice() + " DA");
        price.setStyle("-fx-text-fill:#27ae60; -fx-font-size:16; -fx-font-weight:bold;");

        Label seats = new Label(t.getPlaces() + " places libres");
        seats.setStyle("-fx-font-size:11;");

        box.getChildren().addAll(h1, h2, price, seats);

        return box;
    }
    @FXML
    private int handleProfileButton(ActionEvent event){
        return 1;
    }

    public void handleSettingButton(ActionEvent actionEvent) {
    return ;
    }
}
