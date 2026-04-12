package com.akgroup.user.service.UserService.controllers;

import com.akgroup.user.service.UserService.entities.User;
import com.akgroup.user.service.UserService.payload.ApiResponse;
import com.akgroup.user.service.UserService.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class controller {
    @Autowired
    private UserService userService;

    //saveUser
    @PostMapping("/createUser")
    public ResponseEntity<User> createUser(@RequestBody User user){
        User savedUser = this.userService.saveUser(user);
        return new ResponseEntity<User>(savedUser, HttpStatus.CREATED);
    }
    //getUser
    @GetMapping("/getUser/{userId}")
    public ResponseEntity<User> getUser(@PathVariable String userId){
        User user = this.userService.getUser(userId);
        return new ResponseEntity<User>(user,HttpStatus.OK);
    }
    //updateUser
    @PutMapping("/updateUser/{userId}")
    public ResponseEntity<User> updateUser(@PathVariable String userId,@RequestBody User user){
        User updatedUser = this.userService.updateUser(userId, user);
        return new ResponseEntity<User>(updatedUser,HttpStatus.CREATED);
    }

    //deleteUser
    @DeleteMapping("/deleteUser/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable String userId){
        this.userService.deleteUser(userId);

        return new ResponseEntity<String>("User is Deleted Successfully", HttpStatus.OK);
    }
    //getAllusers
    @GetMapping("/getAllUsers")
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> allUsers = this.userService.getAllUsers();
        return new ResponseEntity<>(allUsers,HttpStatus.OK);
    }

}
