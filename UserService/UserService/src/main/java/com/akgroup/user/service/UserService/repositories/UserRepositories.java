package com.akgroup.user.service.UserService.repositories;

import com.akgroup.user.service.UserService.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepositories extends JpaRepository<User, String> {

}
