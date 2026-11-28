package com.travelease.backend.repositories;

import com.travelease.backend.models.Review;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface ReviewRepository extends MongoRepository<Review, String> {
    List<Review> findByBusId(String busId);
}