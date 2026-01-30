package com.ratingservices.rating.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ratingservices.rating.entity.Rating;
import com.ratingservices.rating.service.service_implementation.RatingserviceImpl;

@RestController
@RequestMapping("api/rating")
public class RatingController {

    @Autowired
    RatingserviceImpl ratingserviceImpl;

    @PostMapping("/create")
    public ResponseEntity<Rating> create(@RequestBody Rating rating) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ratingserviceImpl.create(rating));
    }

    // get All
    @GetMapping("/list")
    public ResponseEntity<List<Rating>> getRating() {
        return ResponseEntity.ok(ratingserviceImpl.getAll());
    }

    // get rating by userId
    @GetMapping("/userRating/{userId}")
    public ResponseEntity<List<Rating>> getRatingByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(ratingserviceImpl.getRatingByUserId(userId));
    }

    // get rating by hotelId
    @GetMapping("/hotelRating/{hotelId}")
    public ResponseEntity<List<Rating>> getRatingByHotelId(@PathVariable String hotelId) {
        return ResponseEntity.ok(ratingserviceImpl.getRatingByHotelId(hotelId));
    }

}
