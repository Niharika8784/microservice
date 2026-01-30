package com.practice.microservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.practice.microservices.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {
    
}
 