package com.akgroup.user.service.UserService.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
public class Rating {

    private String ratingId;
    private String userId;
    private String HotelId;

    private int rating;
    private String feedback;

    private Hotel hotel;

}
