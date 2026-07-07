package com.project.batch_booking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "pricing")
@Data
public class Pricing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;

    private String country;
    private Double price;
    private String currency;
}
