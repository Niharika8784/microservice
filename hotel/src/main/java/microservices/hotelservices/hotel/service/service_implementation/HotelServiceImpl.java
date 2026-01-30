package microservices.hotelservices.hotel.service.service_implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import microservices.hotelservices.hotel.entity.Hotel;
import microservices.hotelservices.hotel.exception.ResourceNotFoundException;
import microservices.hotelservices.hotel.repository.HotelRepository;
import microservices.hotelservices.hotel.service.service_interface.HotelService;

@Service
public class HotelServiceImpl implements HotelService{

    @Autowired
    HotelRepository hotelRepository;

    @Override
    public Hotel create(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    @Override
    public Hotel getById(int id){
      return hotelRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Hotel Not Found At This Given Id: " + id));

    }

    @Override
    public List<Hotel> getAll() {
        return hotelRepository.findAll();
    }

    @Override
    public Hotel getAllTest() {
        //(for multiple same values of a column ) while providing Hotel returnType it's getting error (non unique) and if providing List<Hotel> as returnType then no errors found 
        return hotelRepository.findByName("nick");
    }
}
