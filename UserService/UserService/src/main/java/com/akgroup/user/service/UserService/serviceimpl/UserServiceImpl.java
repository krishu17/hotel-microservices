package com.akgroup.user.service.UserService.serviceimpl;

import com.akgroup.user.service.UserService.entities.Hotel;
import com.akgroup.user.service.UserService.entities.Rating;
import com.akgroup.user.service.UserService.entities.User;
import com.akgroup.user.service.UserService.exceptions.ResourceNotFoundException;
import com.akgroup.user.service.UserService.external.services.HotelService;
import com.akgroup.user.service.UserService.repositories.UserRepositories;
import com.akgroup.user.service.UserService.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepositories userRepositories;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;
    @Override
    public User saveUser(User user) {
        // generates unique userid in string
        String userId = UUID.randomUUID().toString();
        user.setUserId(userId);
        return this.userRepositories.save(user);
    }

    @Override
    public List<User> getAllUsers() {

        return this.userRepositories.findAll();
    }


    //get single user
    @Override
    public User getUser(String userId) {
        // get User by User id From UserRepositories
        User user = this.userRepositories.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User Id is not Found" + userId));
        //fetch rating of the above user using Rating Service
        //http://localhost:8092/ratings/users/ba280937-fd98-428b-8260-757610b9648c
      //  Rating[] forRatingObject = restTemplate.getForObject("http://localhost:8092/ratings/users/"+user.getUserId(), Rating[].class);
        Rating[] forRatingObject = restTemplate.getForObject("http://RATINGSERVICE/ratings/users/"+user.getUserId(), Rating[].class);

        List<Rating> ratings = Arrays.stream(forRatingObject).toList();

        List<Rating> listOfRatings =  ratings.stream().map(rating -> {
           // api call to Hotel service to get Hotel
            // http://localhost:8091/hotels/getHotel/6cfc3563-bd6f-40a9-939a-ae630837b5d4
     //   ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://localhost:8091/hotels/getHotel/"+rating.getHotelId(), Hotel.class);
     //   ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HOTELSERVICE/hotels/getHotel/"+rating.getHotelId(), Hotel.class)
     //   Hotel hotel = forEntity.getBody();
            //Using feignClient
            Hotel hotel = hotelService.getHotel(rating.getHotelId());
            //  set the hotel to rating
           rating.setHotel(hotel);
            // return the ratings
           return rating;

       }).collect(Collectors.toList());

        user.setRatings(listOfRatings);

        return user;
    }

    @Override
    public User updateUser(String userId, User user) {
        User user1 = this.userRepositories.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User id is Not found for this id" + userId));

        user1.setName(user.getName());
        user1.setEmail(user.getEmail());
        user1.setAbout(user.getAbout());
        User savedUser = this.userRepositories.save(user1);
        return savedUser;
    }

    @Override
    public void deleteUser(String userId) {
        User user = this.userRepositories.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User Id Is Not Found for this id" + userId));
        this.userRepositories.delete(user);
    }
}
