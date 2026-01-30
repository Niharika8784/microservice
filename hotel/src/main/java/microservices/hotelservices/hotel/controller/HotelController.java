package microservices.hotelservices.hotel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import microservices.hotelservices.hotel.entity.Hotel;
import microservices.hotelservices.hotel.service.service_interface.HotelService;

@RestController
@RequestMapping("/api/hotel/")
public class HotelController {
    
    @Autowired
    HotelService hotelService;

    // create
    @PostMapping("/create")
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel){
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.create(hotel));
    }

    // get by id
    @GetMapping("/{id}")
    public ResponseEntity<Hotel> getById(@PathVariable int id){
        return ResponseEntity.status(HttpStatus.OK).body(hotelService.getById(id));
    }

    @GetMapping("/list")
    public ResponseEntity<List<Hotel>> getAll(){
        return ResponseEntity.ok(hotelService.getAll());
        // return ResponseEntity.status(HttpStatus.OK
        // ).body(hotelService.getAll());
        
    }

    @PostMapping("/test")
    public ResponseEntity<Hotel> getAllTest(){
        return ResponseEntity.ok(hotelService.getAllTest());
    }
}
