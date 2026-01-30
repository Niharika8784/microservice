package microservices.hotelservices.hotel.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/staff")
public class StaffController {
    
    @GetMapping("/list")
    public ResponseEntity<List<String>> getStaff(){
        List<String> list = Arrays.asList("Ram", "Seeta", "Krishna", "Radha");
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
