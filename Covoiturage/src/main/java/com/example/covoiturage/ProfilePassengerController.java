package com.example.covoiturage;

import Classes.Trajets;
import Classes.User;
import Classes.passenger;
import javafx.animation.FadeTransition;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ProfilePassengerController {
    @FXML
    Text PassengerName;
    @FXML Text PassengerEmail;
    @FXML Text PassengerNum;
    @FXML Label TrajetsEff;
    @FXML Label EconomieReal;
    @FXML Label MemberSince;
    @FXML Text trajetsEFFe;
    @FXML
    private VBox trajetsContainer2;
    private final List<Trajets> allTrajets = new ArrayList<>();
    public void initialize() {
        // Temporary data for demo
        allTrajets.add(new Trajets("Oran", "Alger", LocalDate.now(), 800));
        allTrajets.add(new Trajets("Oran", "Alger", LocalDate.now().plusDays(1),  700 ));
        allTrajets.add(new Trajets("Alger", "Constantine", LocalDate.now(), 1200));
        List<Trajets> results = new ArrayList<>(allTrajets);
        passenger user = new passenger("medjahed","ayoub","0799858032","ayoubmedjahed1@gmail.com","passwordwsayyi",2024,28);
        // Display with animation
        showAnimatedResults(results);
        PassengerName.setText(user.getLastname()+" "+ user.getFirstname());
        PassengerEmail.setText(user.getEmail());
        PassengerNum.setText(String.valueOf(user.getPhonenumber()));
        TrajetsEff.setText(String.valueOf(user.trajetsAmount)) ;
        MemberSince.setText(String.valueOf(user.getMemberSince()));
        EconomieReal.setText("2181 DA");
        trajetsEFFe.setText(String.valueOf(user.trajetsAmount)) ;
    }
    private void showAnimatedResults(List<Trajets> trajets) {

        if (trajets.isEmpty()) {
            trajetsContainer2.setVisible(false); // hide if no results
            return;
        }

        // Show the container
        trajetsContainer2.setVisible(true);

        for (Trajets t : trajets) {

            VBox card = createTrajetCard(t);
            card.setOpacity(0); // start invisible

            trajetsContainer2.getChildren().add(card);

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
        VBox.setMargin(box, new Insets(10, 10, 10, 10));
        box.setStyle("-fx-background-color: #ffffff; -fx-padding:5; "
                + "-fx-background-radius:10; "
                + "-fx-effect:dropshadow(three-pass-box, rgba(0,0,0,0.1), 5,0,0,2);");

        HBox h1 = new HBox(5);
        h1.getChildren().addAll(
                new Label(t.getDepart() + " → " + t.getDestination()),
                new Label("• " + t.getDate().toString())
        );

        Label price = new Label(t.getPrice() + " DA");
        price.setStyle("-fx-text-fill:#27ae60; -fx-font-size:16; -fx-font-weight:bold;");
        box.getChildren().addAll(h1, price);

        return box;
    }
}
