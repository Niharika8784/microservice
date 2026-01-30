package com.practice.microservices.service_implementation;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.practice.microservices.entity.Hotel;
import com.practice.microservices.entity.Rating;
import com.practice.microservices.entity.User;
import com.practice.microservices.exception.ResourceNotFoundException;
import com.practice.microservices.external_services.HotelService;
import com.practice.microservices.repository.UserRepository;
import com.practice.microservices.service_interface.UserServiceInterface;

@Service
public class UserServiceImplementation implements UserServiceInterface {

    private Logger logger = LoggerFactory.getLogger(UserServiceImplementation.class);

    @Autowired
    UserRepository userRepository;

    @Autowired
    RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    @Override
    public User saveUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public List<User> getAll() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(int id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User Not Found At The Given id " + id));
        // ResponseEntity<ArrayList> ratingEntity =
        // restTemplate.getForEntity("http://localhost:8083/api/rating/userRating/"+user.getUserId(),
        // ArrayList.class);
          // user.setRating(ratingEntity.getBody());

        Rating[] rating = restTemplate
                .getForObject("http://RATING-SERVICE/api/rating/userRating/" + user.getUserId(), Rating[].class);
        List<Rating> list = Arrays.stream(rating).toList();
       List<Rating> ratingList = list.stream().map(output ->{
    //    ResponseEntity<Hotel> hotelEntity = restTemplate.getForEntity("http://HOTEL-SERVICE/api/hotel/"+output.getHotelId(), Hotel.class);
      // Hotel hotel = hotelEntity.getBody();
      Hotel hotel = hotelService.getHotel(output.getHotelId());
       //logger.info("status code :: {}", hotelEntity.getStatusCode());
       output.setHotel(hotel);
            return output;
        }).collect(Collectors.toList());
        user.setRating(ratingList);
        logger.info(" data by using external api:: {}", rating);
        return user;
    }

    @Override
    public User updateUser(User user, int id) {
        Optional<User> data = userRepository.findById(id);
        User dataToReturn = null;
        if (data.isPresent()) {
            User dataToUpdate = data.get();
            dataToUpdate.setAbout(user.getAbout());
            dataToUpdate.setEmail(user.getEmail());
            dataToUpdate.setName(user.getName());
            dataToUpdate.setImageUrl(user.getImageUrl());

            dataToReturn = userRepository.save(dataToUpdate);

        }
        return dataToReturn;

    }

}
