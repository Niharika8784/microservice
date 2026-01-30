package com.ratingservices.rating.service.service_implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ratingservices.rating.entity.Rating;
import com.ratingservices.rating.repository.RatingRepository;
import com.ratingservices.rating.service.service_interface.RatingService;

@Service
public class RatingserviceImpl implements RatingService{

    @Autowired
    RatingRepository ratingRepository;

    @Override
    public Rating create(Rating rating) {
        return ratingRepository.save(rating);
    }

    @Override
    public List<Rating> getAll() {
        return ratingRepository.findAll();
    }

    @Override
    public Rating getById(String id) {
       return ratingRepository.findById(id).get();
    }

    @Override
    public List<Rating> getRatingByUserId(String id) {
       return ratingRepository.findByUserId(id);
    }


    @Override
    public List<Rating> getRatingByHotelId(String id) {
       return ratingRepository.findByHotelId(id); 
    }
    
}
