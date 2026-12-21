package com.connect.active.controller;

import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.service.interface_.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {
    @Autowired
    UserService userService;
    @PostMapping("/login")
    private boolean loginUser(@RequestBody LoginUserDTO user)
    {
        return userService.loginUser(user);
    }
    @PostMapping("/register")
    private boolean registerUser(@RequestBody RegisterUserDTO user)
    {
        return userService.registerUser(user);
    }
    @PostMapping("/log-out")
    private void logoutUser(@RequestBody String name)
    {
        userService.logOutUser(name);
    }


}
