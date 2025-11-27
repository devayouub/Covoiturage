package Classes;

import java.time.LocalDate;

public class Trajets {

    private String depart;
    private String destination;
    private LocalDate date;
    private String driverName;
    private double rating;
    private int price;
    private int places;

    public Trajets(String depart, String destination, LocalDate date,
                   String driverName, int price, int places) {
        this.depart = depart;
        this.destination = destination;
        this.date = date;
        this.driverName = driverName;
        this.rating = 4.5; // default rating (can modify as needed)
        this.price = price;
        this.places = places;
    }

    public Trajets(String depart, String destination, LocalDate date, int price) {
        this.depart = depart;
        this.destination = destination;
        this.date = date;
        this.price = price;
    }

    // ======================
    // GETTERS & SETTERS
    // ======================
    public String getDepart() {
        return depart;
    }

    public void setDepart(String depart) {
        this.depart = depart;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPlaces() {
        return places;
    }

    public void setPlaces(int places) {
        this.places = places;
    }
}
