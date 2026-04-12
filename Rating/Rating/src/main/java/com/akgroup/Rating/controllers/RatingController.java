package com.akgroup.Rating.controllers;

import com.akgroup.Rating.entities.Rating;
import com.akgroup.Rating.service.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;
    @PostMapping("/createRatings")
    public ResponseEntity<Rating> createRating(@RequestBody Rating rating){
        Rating rating1 = this.ratingService.crateRating(rating);
        return new ResponseEntity<Rating>(rating1, HttpStatus.CREATED);
    }

    @GetMapping("/getAllRatings")
    public ResponseEntity<List<Rating>> getAllRatings(){
        List<Rating> allRatings = this.ratingService.getAllRatings();

        return new ResponseEntity<List<Rating>>(allRatings,HttpStatus.OK);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<List<Rating>> getRatingsByUserId(@PathVariable String userId){
        List<Rating> allRatings = this.ratingService.getRatingByUserId(userId);
        return new ResponseEntity<List<Rating>>(allRatings,HttpStatus.OK);
    }

    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<List<Rating>> getRatingsByHotelId(@PathVariable String hotelId){
        List<Rating> allRatings = this.ratingService.getRatingByHotelId(hotelId);

        return new ResponseEntity<List<Rating>>(allRatings,HttpStatus.OK);
    }


}
