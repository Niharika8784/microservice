package com.practice.microservices;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import com.practice.microservices.entity.Rating;
import com.practice.microservices.external_services.RatingService;

@SpringBootTest
class MicroservicesApplicationTests {

	@Autowired
	private RatingService ratingService;

	@Test
	void contextLoads() {
	}

	@Test
	void createRating(){
		Rating rating =  Rating.builder().rating(10).userId(null).hotelId(null).hotel(null).feedback( "this is created by using feign client").build();
		ResponseEntity<Rating> saveRating = ratingService.createRating(rating);
		System.out.println(saveRating.getStatusCode());
		saveRating.getBody();
		saveRating.getHeaders();
	}
}
