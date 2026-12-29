package com.connect.active.controller;

import com.connect.active.dto.AuthRecord;
import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.dto.VerifyUserDto;
import com.connect.active.entities.User;
import com.connect.active.entities.VerificationCode;
import com.connect.active.repo.RefreshTokenRepository;
import com.connect.active.service.implementation.JWTService;
import com.connect.active.service.implementation.RefreshTokenService;
import com.connect.active.service.implementation.VerificationService;
import com.connect.active.service.interface_.EmailService;
import com.connect.active.service.interface_.RefreshTokenInterface;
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
import java.util.Map;

import static com.connect.active.utils.EmailEnum.VERIFY_CODE;

@RestController
public class UserController {
    @Autowired
    UserService userService;
    @Autowired
    VerificationService verificationService;
    @Autowired
    JWTService jwtService;
    @Autowired
    RefreshTokenRepository refreshTokenRepository;
    @Autowired
    RefreshTokenService tokenService;
    @PostMapping("/login")
    private ResponseEntity<?> loginUser(@RequestBody LoginUserDTO user)
    {
        if(userService.loginUser(user)) {
            String token = jwtService.generateToken(user.getEmail());
            System.out.println(token);
                return ResponseEntity.ok(tokenService.createTokens(user.getEmail()));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("password or email is incorrect");

    }
    @PostMapping("/send-verify-code")
    private ResponseEntity<Boolean>sendVerificationCode(@RequestBody VerifyUserDto dto) throws NoSuchAlgorithmException, MessagingException, IOException {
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
    @PostMapping("/refresh")

    public ResponseEntity<?> refreshToken(@RequestBody Map<String, String> payload)
    {
        String requestToken = payload.get("refreshToken");
        return refreshTokenRepository.findByToken(requestToken).map(
                token->
                {
                    if(tokenService.isTokenExpired(token))
                    {
                        refreshTokenRepository.delete(token);
                        return ResponseEntity.badRequest().body("Refresh Token already expired, please login in again");
                    }
                    String newJwt = jwtService.generateToken(token.getUser().getEmail());
                    return ResponseEntity.ok(Map.of("token", newJwt));
                }
        ).orElse(ResponseEntity.badRequest().body("invalid refreshToken"));
    }
    @PostMapping("/log-out")
    private ResponseEntity<?> logoutUser(@RequestBody Map<String, String> payload)
    {
        return userService.logOutUser(payload);
    }

}
