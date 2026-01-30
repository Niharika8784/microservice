package com.practice.microservices.entity;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.DynamicUpdate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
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
@DynamicUpdate(true)

@Entity
@Table(name="user_services")
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int userId;

    @Column(name = "Name", length = 10)
    private String name;

    @Column(name = "Password")
    private String password;
   
    @Column(name = "Email")
    private String email;

    @Column(name = "ImageUrl")
    private String imageUrl;

    @Column(name = "about")
    private String about;

     @Transient
     private List<Rating> rating = new ArrayList<>();

    // @Transient
    // private Object rating;

}
