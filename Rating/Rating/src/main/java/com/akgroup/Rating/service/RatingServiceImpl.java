package com.akgroup.Rating.service;

import com.akgroup.Rating.entities.Rating;
import com.akgroup.Rating.repositories.RatingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RatingServiceImpl implements RatingService{
    @Autowired
    private RatingRepo ratingRepo;
    @Override
    public Rating crateRating(Rating rating) {
        rating.setRatingId(UUID.randomUUID().toString());
        return this.ratingRepo.save(rating);
    }

    @Override
    public List<Rating> getAllRatings() {

        return this.ratingRepo.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {

        return this.ratingRepo.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByHotelId(String hotelId) {

        return this.ratingRepo.findByHotelId(hotelId);
    }
}
