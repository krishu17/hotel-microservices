package com.akgroup.HotelService.controller;

import com.akgroup.HotelService.entities.Hotel;
import com.akgroup.HotelService.services.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    @Autowired
    private HotelService hotelService;
    @PostMapping("/createHotel/")
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel){
        Hotel serviceHotel = this.hotelService.createHotel(hotel);
        System.out.println("Entering into COntroller.......");
        return new ResponseEntity<Hotel>(serviceHotel, HttpStatus.CREATED);
    }
    @GetMapping("/getHotel/{hotelId}")
    public ResponseEntity<Hotel> getHotel(@PathVariable String hotelId){
        Hotel serviceHotel = this.hotelService.getHotel(hotelId);
        return new ResponseEntity<Hotel>(serviceHotel, HttpStatus.OK);
    }
    @GetMapping("/getAllHotels")
    public ResponseEntity<List<Hotel>> getAllHotels(){
        List<Hotel> serviceHotels = this.hotelService.getAllHotels();
        return new ResponseEntity<List<Hotel>>(serviceHotels, HttpStatus.OK);
    }

}
