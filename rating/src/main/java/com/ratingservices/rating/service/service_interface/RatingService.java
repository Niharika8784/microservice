package com.ratingservices.rating.service.service_interface;

import java.util.List;

import com.ratingservices.rating.entity.Rating;

public interface RatingService {
    
    // create
    public Rating create(Rating rating);

    // getAll
    public List<Rating> getAll();

    // getById
    public Rating getById(String id);

    // get all by userId
    public List<Rating> getRatingByUserId(String id);

    // get rating by hotel
    public List<Rating> getRatingByHotelId(String id);
}
