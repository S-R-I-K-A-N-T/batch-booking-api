package com.project.batch_booking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "slot")
@Data
public class Slot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String batchName; // "india and international"
    private String day; // saturday and sunday
    private String slotDate; //date of slot
    private String slotTime; // booking time
    private String country;
    private int maxCapacity;
    private int bookedCount; // increase increase people
}
