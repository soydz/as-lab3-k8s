package com.soydz.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "aircraft_name", nullable = false)
    private @NotNull String aircraftName;
    @Column(name = "flight_number", nullable = false)
    private @NotNull String flightNumber;
    @Column(nullable = false)
    private @NotNull String origin;
    @Column(nullable = false)
    private @NotNull String destination;
    @Column(nullable = false)
    private @NotNull int capacity;
    @Column(name = "passenger_rating")
    @Min(value = 1, message = "must be greater than or equal to 1")
    @Max(value = 5, message = "must be less than or equal to 5")
    private int passengerRating;
    @Column(name = "flight_plan", nullable = false)
    private @NotNull long flightPlan;
    private boolean completed;

    public Flight() {
    }

    public Flight(String aircraftName, String flightNumber, String origin, String destination, int capacity, int passengerRating, long flightPlan, boolean completed) {
        this.aircraftName = aircraftName;
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.capacity = capacity;
        this.passengerRating = passengerRating;
        this.flightPlan = flightPlan;
        this.completed = completed;
    }

    public Long getId() {
        return id;
    }

    public String getAircraftName() {
        return aircraftName;
    }

    public void setAircraftName(String aircraftName) {
        this.aircraftName = aircraftName;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getPassengerRating() {
        return passengerRating;
    }

    public void setPassengerRating(int passengerRating) {
        this.passengerRating = passengerRating;
    }

    public long getFlightPlan() {
        return flightPlan;
    }

    public void setFlightPlan(long flightPlan) {
        this.flightPlan = flightPlan;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
