package com.connect.active.controller;

import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.entities.User;
import com.connect.active.service.interface_.EmailService;
import com.connect.active.service.interface_.UserService;
import com.connect.active.utils.SecureRandomNumberGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;

import static com.connect.active.utils.EmailEnum.VERIFY_CODE;

@RestController
public class UserController {
    @Autowired
    UserService userService;
    @Autowired
    EmailService emailService;
    @PostMapping("/login")
    private boolean loginUser(@RequestBody LoginUserDTO user)
    {
        return userService.loginUser(user);
    }
    @PostMapping("/register")
    private ResponseEntity<User> registerUser(@RequestBody RegisterUserDTO user) throws NoSuchAlgorithmException, IOException {
        System.out.println("Hello new user");
        emailService.sendMail(VERIFY_CODE, user.email());
        User newUser = userService.addUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
    }
    @PostMapping("/log-out")
    private void logoutUser(@RequestBody String name)
    {
        userService.logOutUser(name);
    }


}
