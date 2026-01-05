package com.travel.travel_booking.model;

import jakarta.persistence.Entity;
import java.time.LocalDateTime;

@Entity
public class CarRental extends Listing {

    private String location;
    private LocalDateTime pickupDate;
    private LocalDateTime dropoffDate;
    private String carType;

    public CarRental() {
    }

    // Getters and Setters
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDateTime getPickupDate() {
        return pickupDate;
    }

    public void setPickupDate(LocalDateTime pickupDate) {
        this.pickupDate = pickupDate;
    }

    public LocalDateTime getDropoffDate() {
        return dropoffDate;
    }

    public void setDropoffDate(LocalDateTime dropoffDate) {
        this.dropoffDate = dropoffDate;
    }

    public String getCarType() {
        return carType;
    }

    public void setCarType(String carType) {
        this.carType = carType;
    }
}
