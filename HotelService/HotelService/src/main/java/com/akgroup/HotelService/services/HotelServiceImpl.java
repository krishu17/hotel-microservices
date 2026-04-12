package com.akgroup.HotelService.services;

import com.akgroup.HotelService.entities.Hotel;
import com.akgroup.HotelService.exceptions.ResourceNotFoundException;
import com.akgroup.HotelService.repositories.HotelRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class HotelServiceImpl implements HotelService{
    @Autowired
    private HotelRepo hotelRepo;
    @Override
    public Hotel createHotel(Hotel hotel) {
        String newId = UUID.randomUUID().toString();
        System.out.println("In Service impl===================Before setting value"+newId);
        hotel.setHId(newId);
        System.out.println("In Service impl===================After setting value"+newId);
        return this.hotelRepo.save(hotel);
    }

    @Override
    public List<Hotel> getAllHotels() {
        return this.hotelRepo.findAll();
    }

    @Override
    public Hotel getHotel(String hotelId) {
        return this.hotelRepo.findById(hotelId).orElseThrow(()-> new ResourceNotFoundException("This Hotel is not present with id"+hotelId));
    }
}
