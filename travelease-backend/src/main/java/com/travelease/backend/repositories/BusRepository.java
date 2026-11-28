package com.travelease.backend.repositories;

import com.travelease.backend.models.Bus;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface BusRepository extends MongoRepository<Bus, String> {
    
    // The "Golden" method: Handles Case-Insensitivity and Date Range in one go
    List<Bus> findByFromCityIgnoreCaseAndToCityIgnoreCaseAndDepartureTimeBetween(
            String fromCity, 
            String toCity, 
            LocalDateTime startOfDay, 
            LocalDateTime endOfDay
    );

    List<Bus> findByOperator(String operator);
}