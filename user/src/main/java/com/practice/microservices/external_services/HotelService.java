package com.practice.microservices.external_services;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.practice.microservices.entity.Hotel;

@Component
@FeignClient(name = "HOTEL-SERVICE")
public interface HotelService {
    
    // get user
    @GetMapping("/api/hotel/{hotelId}")
    Hotel getHotel(@PathVariable("hotelId") String hotelId);


}
