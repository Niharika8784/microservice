package microservices.hotelservices.hotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import microservices.hotelservices.hotel.entity.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, Integer>{

  Hotel findByName(String name);
    
}
