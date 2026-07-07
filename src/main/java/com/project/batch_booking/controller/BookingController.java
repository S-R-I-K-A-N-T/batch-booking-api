package com.project.batch_booking.controller;

import com.project.batch_booking.entity.Booking;
import com.project.batch_booking.service.BookingService;
import com.project.batch_booking.entity.Pricing;
import com.project.batch_booking.entity.Slot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @GetMapping("/pricing")
    public ResponseEntity<Pricing> getPricing(@RequestParam String country) {
        return ResponseEntity.ok(bookingService.getPricing(country));
    }

    @GetMapping("/slots")
    public ResponseEntity<List<Slot>> getSlots(@RequestParam String country) {
        return ResponseEntity.ok(bookingService.getAvailableSlots(country));
    }

    // POST register booking
    // Body: { "name": "Rahul", "email": "rahul@gmail.com", "phone": "9999999999", "country": "IN" }
    @PostMapping("/booking/register")
    public ResponseEntity<Booking> register(@RequestBody Booking booking) {
        return ResponseEntity.ok(bookingService.createBooking(booking));
    }

    // PUT confirm payment
    // Example: /api/booking/confirm/1
    @PutMapping("/booking/confirm/{id}")
    public ResponseEntity<Booking> confirmPayment(@PathVariable int id) {
        return ResponseEntity.ok(bookingService.confirmPayment(id));
    }

    // GET all bookings — admin
    @GetMapping("/admin/bookings")
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingService.getAllBookings());
    }
}
