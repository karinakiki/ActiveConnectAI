package com.connect.active.controller;

import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.dto.VerifyUserDto;
import com.connect.active.entities.User;
import com.connect.active.entities.VerificationCode;
import com.connect.active.service.implementation.JWTService;
import com.connect.active.service.implementation.VerificationService;
import com.connect.active.service.interface_.EmailService;
import com.connect.active.service.interface_.UserService;
import com.connect.active.utils.SecureRandomNumberGenerator;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;

import static com.connect.active.utils.EmailEnum.VERIFY_CODE;

@RestController
public class UserController {
    @Autowired
    UserService userService;
    @Autowired
    EmailService emailService;
    @Autowired
    VerificationService verificationService;
    @Autowired
    JWTService jwtService;
    @PostMapping("/login")
    private ResponseEntity<String> loginUser(@RequestBody LoginUserDTO user)
    {
        if(userService.loginUser(user))
            return ResponseEntity.status(HttpStatus.ACCEPTED).body(jwtService.generateToken(user.getEmail()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("password or email is incorrect");

    }
    @PostMapping("/send-verify-code")
    private ResponseEntity<Boolean>sendVerificationCode(@RequestBody VerifyUserDto dto) throws NoSuchAlgorithmException, MessagingException, UnsupportedEncodingException {
        verificationService.sendCode(dto.email());
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/register")
    private ResponseEntity<String> registerUser(@RequestBody RegisterUserDTO dto){
        System.out.println("Hello new user");

        if (!verificationService.verify(dto.email(), dto.code())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid or expired code");
        }
        userService.addUser(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(jwtService.generateToken(dto.email()));
    }
    @PostMapping("/log-out")
    private void logoutUser(@RequestBody String name)
    {
        userService.logOutUser(name);
    }


}
