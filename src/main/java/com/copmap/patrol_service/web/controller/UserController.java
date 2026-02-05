package com.copmap.patrol_service.web.controller;

import com.copmap.patrol_service.domain.entity.User;
import com.copmap.patrol_service.domain.repository.UserRepo;
import com.copmap.patrol_service.web.dto.CreateUserRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserRepo userRepo;

    public UserController(UserRepo userRepo) {
        this.userRepo = userRepo;
    }
//just to test petrols after adding the user
    @PostMapping
    public User createUser(@RequestBody CreateUserRequest request) {
        User user = new User();
        user.setName(request.getName());
        user.setRole(request.getRole());
        return userRepo.save(user);
    }


}
