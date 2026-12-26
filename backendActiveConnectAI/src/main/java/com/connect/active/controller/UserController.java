package com.connect.active.controller;

import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.entities.User;
import com.connect.active.service.interface_.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class UserController {
    @Autowired
    UserService userService;
    @PostMapping("/login")
    private boolean loginUser(@RequestBody LoginUserDTO user)
    {
        return userService.loginUser(user);
    }
    @PostMapping("/register")
    private ResponseEntity<User> registerUser(@RequestBody RegisterUserDTO user)
    {
        System.out.println("Hello new user");
        User newUser = userService.addUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }
    @PostMapping("/log-out")
    private void logoutUser(@RequestBody String name)
    {
        userService.logOutUser(name);
    }


}
