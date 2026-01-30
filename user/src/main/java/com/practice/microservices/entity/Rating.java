package com.practice.microservices.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Rating {
    
    private String ratingId;
    private String  userId;
    private String hotelId;
    private String feedback;
    private int rating;
    private Hotel hotel;

    // public Rating(){
    //    hotel = new Hotel();
    // }
}
