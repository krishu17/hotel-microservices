package com.akgroup.user.service.UserService.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "micro_users")
public class User {

    @Id
    @Column(name = "ID")
    private String userId;
    @Column(name = "NAME")
    private String name;
    @Column(name = "EMAIL")
    private String email;
    @Column(name = "ABOUT")
    private String about;

    //Transient Annotation will help to not save ratings table in database.
    // ArrayList is for making rating section blank and not null, we will call ratings from other microservice
    @Transient
    private List<Rating> ratings = new ArrayList<>();
}
