package com.project.batch_booking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "bookings")
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String email;
    private String phone;
    private String country;
    private double amountPaid;
    private String paymentStatus;  // "PENDING", "SUCCESS", "FAILED"
    private String bookingStatus;  // "CONFIRMED", "PENDING"

    @ManyToOne
    @JoinColumn(name = "slot_id")
    private Slot slot;
}
