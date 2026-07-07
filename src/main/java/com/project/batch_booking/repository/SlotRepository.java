package com.project.batch_booking.repository;

import com.project.batch_booking.entity.Slot;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SlotRepository extends JpaRepository<Slot, Integer> {

    List<Slot> findByCountry(String country);
    List<Slot> findByCountryAndBookedCountLessThan(String country, int bookedCount);
}
