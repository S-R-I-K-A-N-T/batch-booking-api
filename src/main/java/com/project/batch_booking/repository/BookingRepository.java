package com.project.batch_booking.repository;

import com.project.batch_booking.entity.Booking;
import com.project.batch_booking.entity.Slot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
    List<Booking> findByEmail(String email);
    List<Booking> findBySlot(Slot slot);
}
