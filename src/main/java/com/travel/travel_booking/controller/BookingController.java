package com.travel.travel_booking.controller;

import com.travel.travel_booking.model.Booking;
import com.travel.travel_booking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity<Booking> createBooking(@RequestBody Booking booking) {
        // In a real app, you'd fetch User and Listing by ID here or handle mapping
        // For simplicity, we assume the frontend sends full objects or IDs tailored for
        // deserialization
        // But with JPA, sending { "user": { "id": 1 }, "listing": { "id": 2 } ... }
        // works if entities are structured right.
        return ResponseEntity.ok(bookingService.saveBooking(booking));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Booking>> getBookingsByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(bookingService.getBookingsByUser(userId));
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }
}
