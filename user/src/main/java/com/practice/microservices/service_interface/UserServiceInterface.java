package com.practice.microservices.service_interface;

import java.util.List;

import com.practice.microservices.entity.User;

public interface UserServiceInterface {
    
    User saveUser(User user);
    List<User> getAll();
    User getUser(int id);
    User updateUser(User user, int id);
}
