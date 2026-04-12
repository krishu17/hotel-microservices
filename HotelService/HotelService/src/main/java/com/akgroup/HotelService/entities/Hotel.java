package com.akgroup.HotelService.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "Hotels")
public class Hotel {

    @Id
    @Column(name = "HOTEL_ID")
    private String hId;
    @Column(name = "HOTEL_NAME")
    private String name;
    @Column(name = "HOTEL_LOCATION")
    private String location;
    @Column(name = "HOTEL_ABOUT")
    private String about;

}
