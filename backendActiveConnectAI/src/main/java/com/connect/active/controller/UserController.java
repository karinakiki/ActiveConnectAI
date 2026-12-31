package com.connect.active.controller;

import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.ProfileDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.dto.VerifyUserDto;
import com.connect.active.repo.RefreshTokenRepository;
import com.connect.active.repo.UserRepository;
import com.connect.active.service.implementation.JWTService;
import com.connect.active.service.implementation.RefreshTokenService;
import com.connect.active.service.implementation.VerificationService;
import com.connect.active.service.interface_.UserService;
import jakarta.mail.MessagingException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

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
    @Autowired
    UserRepository userRepository;
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginUserDTO user)
    {
        if(userService.loginUser(user)) {
            String token = jwtService.generateToken(user.getEmail());
            System.out.println(token);
                return ResponseEntity.ok(tokenService.createTokens(user.getEmail()));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("password or email is incorrect");
    }
    @PostMapping("/send-verify-code")
    public ResponseEntity<?>sendVerificationCode(@RequestBody VerifyUserDto dto) throws NoSuchAlgorithmException, MessagingException, IOException {
        if(userRepository.findUserByEmail(dto.email()).isPresent())
            return ResponseEntity.status(401).body("Email already present");
        verificationService.sendCode(dto.email());
        return ResponseEntity.status(200).build();
    }
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterUserDTO dto) throws Exception {
        System.out.println("Hello new user");

        if (!verificationService.verify(dto.email(), dto.code())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid or expired code");
        }
        userService.addUser(dto);
        return ResponseEntity.ok(tokenService.createTokens(dto.email()));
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
                        return ResponseEntity.status(401).body("Refresh Token already expired, please login in again");
                    }
                    String newJwt = jwtService.generateToken(token.getUser().getEmail());
                    return ResponseEntity.ok(Map.of("accessToken", newJwt));
                }
        ).orElse(ResponseEntity.badRequest().body("invalid refreshToken"));
    }
    @GetMapping("/api/profile")
    public ResponseEntity<?> getProfile(Authentication authentication)
    {
        return userRepository.findUserByEmail(authentication.getName())
                .<ResponseEntity<?>>map(
                        user ->
                            ResponseEntity.ok(new ProfileDTO(
                                    user.getName(),
                                    user.getForename(),
                                    user.getEmail(),
                                    user.getBdate()
                            ))

                ).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "session unauthorized")));
    }
    @PostMapping("/log-out")
    public ResponseEntity<?> logoutUser(@RequestBody Map<String, String> payload)
    {
        return userService.logOutUser(payload);
    }
    @PostMapping("/api/logout-all")
    public ResponseEntity<?> logoutAll(Authentication authentication)
    {
        tokenService.deleteAllForUser(authentication.getName());
        System.out.println("Logged out successfully");
        return ResponseEntity.noContent().build();
    }

}
