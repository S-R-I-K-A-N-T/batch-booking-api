package com.project.batch_booking.repository;

import com.project.batch_booking.entity.Pricing;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PricingRepository extends JpaRepository<Pricing, Integer> {
    Optional<Pricing> findByCountry(String country);
}
