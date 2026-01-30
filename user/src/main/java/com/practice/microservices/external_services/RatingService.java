package com.practice.microservices.external_services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import com.practice.microservices.entity.Rating;

@FeignClient(name = "RATING-SERVICE")
public interface RatingService {
    
    // create rating
    @PostMapping("/api/rating/create")
    public ResponseEntity<Rating> createRating(Rating values);

    // update rating
    @PutMapping("/api/rating/update/{id}")
    public ResponseEntity<Rating> updateRating(@PathVariable String id, Rating rating);

    // delete rating 
    @DeleteMapping("/api/rating/delete/{id}")
    public void deleteRating(@PathVariable String id);
    
}
