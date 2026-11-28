package com.travelease.backend.repositories;

import com.travelease.backend.models.Booking;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface BookingRepository extends MongoRepository<Booking, String> {
    List<Booking> findByUserId(String userId);
    List<Booking> findByBusId(String busId);
    List<Booking> findByBookingId(String bookingId);
}
