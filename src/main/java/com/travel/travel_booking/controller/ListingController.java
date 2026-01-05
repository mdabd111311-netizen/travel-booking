package com.travel.travel_booking.controller;

import com.travel.travel_booking.model.*;
import com.travel.travel_booking.service.ListingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/listings")
public class ListingController {

    @Autowired
    private ListingService listingService;

    @PostMapping("/flight")
    public ResponseEntity<Listing> createFlight(@RequestBody Flight flight) {
        return ResponseEntity.ok(listingService.saveListing(flight));
    }

    @PostMapping("/hotel")
    public ResponseEntity<Listing> createHotel(@RequestBody Hotel hotel) {
        return ResponseEntity.ok(listingService.saveListing(hotel));
    }

    @PostMapping("/car")
    public ResponseEntity<Listing> createCar(@RequestBody CarRental car) {
        return ResponseEntity.ok(listingService.saveListing(car));
    }

    @GetMapping
    public ResponseEntity<List<Listing>> getAllListings() {
        return ResponseEntity.ok(listingService.getAllListings());
    }

    @GetMapping("/approved")
    public ResponseEntity<List<Listing>> getApprovedListings() {
        return ResponseEntity.ok(listingService.getApprovedListings());
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<?> approveListing(@PathVariable Long id) {
        listingService.approveListing(id);
        return ResponseEntity.ok().build();
    }
}
