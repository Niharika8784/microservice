package microservices.hotelservices.hotel.service.service_interface;

import java.util.List;

import microservices.hotelservices.hotel.entity.Hotel;

public interface HotelService {
    
    // create
    Hotel create(Hotel hotel);

    //get by id
    Hotel getById(int id);

    //get all
    public List<Hotel>  getAll();

    //get all
    public Hotel  getAllTest();
}
