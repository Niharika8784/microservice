package com.practice.microservices.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.practice.microservices.entity.User;
import com.practice.microservices.service_implementation.UserServiceImplementation;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/api/user")
public class UserController {
    Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    UserServiceImplementation userService;

    // create user
    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestBody User user){
       User dataToReturn = userService.saveUser(user);
       return ResponseEntity.status(HttpStatus.CREATED).body(dataToReturn);
    }

    // update user
    @PostMapping("/update/{id}")
    public ResponseEntity<User> updateUser(@RequestBody User user, @PathVariable int id){
       User dataToReturn = userService.updateUser(user, id);
       return ResponseEntity.status(HttpStatus.CREATED).body(dataToReturn);
    }

    // get user by id
    @GetMapping("/{id}")
    @CircuitBreaker(name = "ratingHotelBreaker", fallbackMethod = "ratingHotelFallback")
    public ResponseEntity<User> getSingleUser(@PathVariable int id){
        User dataToReturn =  userService.getUser(id);
        logger.info("Get Single User Handler: UserController");
        return ResponseEntity.ok(dataToReturn);
    }

    // creating fallback method for circuitBreaker
    public ResponseEntity<User> ratingHotelFallback(String id, Exception ex){
        logger.info("fallback is executed because service is down: ", ex.getMessage());
        User user = User.builder().email("nick@gmail.com").about("for testing CircuitBreaker using Resilience4j").userId(90).build();
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    // get all users
    @GetMapping("/list")
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> dataToReturn = userService.getAll();
        return ResponseEntity.ok(dataToReturn);
    }

}
