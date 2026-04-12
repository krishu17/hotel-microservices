package com.akgroup.user.service.UserService.service;

import com.akgroup.user.service.UserService.entities.User;

import java.util.List;

public interface UserService {

    User saveUser(User user);

    List<User> getAllUsers();

    User getUser(String userId);

    User updateUser(String userId, User user);

    void deleteUser(String userId);
}
