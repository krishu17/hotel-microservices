package com.akgroup.Rating.service;

import com.akgroup.Rating.entities.Rating;

import java.util.List;

public interface RatingService {

    //createRating
    Rating crateRating(Rating rating);
    //get All Ratings
    List<Rating> getAllRatings();
    //get ALl Ratings by User Id
    List<Rating> getRatingByUserId(String userId);
    //get All Ratings of Hotel
    List<Rating> getRatingByHotelId(String hotelId);

}
