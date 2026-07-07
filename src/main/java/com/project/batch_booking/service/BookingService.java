package com.project.batch_booking.service;

import com.project.batch_booking.entity.Booking;
import com.project.batch_booking.entity.Pricing;
import com.project.batch_booking.entity.Slot;
import com.project.batch_booking.exception.ResourceNotFoundException;
import com.project.batch_booking.repository.BookingRepository;
import com.project.batch_booking.repository.PricingRepository;
import com.project.batch_booking.repository.SlotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private PricingRepository pricingRepository;

    @Autowired
    private SlotRepository slotRepository;

    public Pricing getPricing(String country){
        return pricingRepository.findByCountry(country)
                .orElseThrow(()-> new ResourceNotFoundException("Pricing not found for: " + country));
    }

    public List<Slot> getAvailableSlots(String country){
        return slotRepository
                .findByCountryAndBookedCountLessThan(country, 20);
    }

    public Booking createBooking(Booking booking){

        List<Slot> availableSlots = getAvailableSlots(booking.getCountry());

        if(availableSlots.isEmpty()) {
            throw new ResourceNotFoundException("No slots available for: " + booking.getCountry());
        }

        Slot slot = availableSlots.get(0);

        booking.setSlot(slot);
        booking.setPaymentStatus("PENDING");
        booking.setBookingStatus("PENDING");

        // Save booking
        Booking savedBooking = bookingRepository.save(booking);

        // Increment slot booked count
        slot.setBookedCount(slot.getBookedCount() + 1);
        slotRepository.save(slot);

        return savedBooking;
    }

    // Confirm payment
    public Booking confirmPayment(int bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found"));

        booking.setPaymentStatus("SUCCESS");
        booking.setBookingStatus("CONFIRMED");

        return bookingRepository.save(booking);
    }

    // Get all bookings (admin)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }


}
