package com.travel.travel_booking.model;

import jakarta.persistence.Entity;
import java.time.LocalDate;

@Entity
public class Hotel extends Listing {

    private String location;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    public Hotel() {
    }

    // Getters and Setters
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }
}
