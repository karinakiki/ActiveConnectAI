package com.connect.active.service.implementation;

import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.entities.User;
import com.connect.active.repo.RefreshTokenRepository;
import com.connect.active.repo.UserRepository;
import com.connect.active.service.interface_.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    RefreshTokenRepository refreshTokenRepository;
    @Autowired
    private final BCryptPasswordEncoder cryptPasswordEncoder;

    public UserServiceImpl(BCryptPasswordEncoder cryptPasswordEncoder) {
        this.cryptPasswordEncoder = cryptPasswordEncoder;
    }

    @Override
    public boolean loginUser(LoginUserDTO dto) {

        String email = dto.getEmail();
        System.out.println("Trying to login the user");
        return userRepository.findUserByEmail(email).map(user->cryptPasswordEncoder.matches(dto.getPassword(),user.getPassword())).orElse(false);
    }
    @Override
    public boolean registerUser(RegisterUserDTO user) {
        return false;
    }

    @Override
    public ResponseEntity<?> logOutUser(Map<String, String> payload) {
        String requestToken = payload.get("refreshToken");
        return
                requestToken==null ?
                        ResponseEntity.badRequest().body("Refresh token is required")
                        :
                        refreshTokenRepository.findByToken(requestToken).map(
                                token->
                                {
                                    refreshTokenRepository.delete(token);
                                    return ResponseEntity.ok("Logged out Successfully");
                                }
                        ).orElse(ResponseEntity.badRequest().body("Invalid refresh Token"));


    }
    @Override
    public User getUserData(String name)
    {
        return userRepository.findUserByName(name).orElseThrow(()->new EntityNotFoundException("User not found: " + name));
    }

    @Override
    public void addUser(RegisterUserDTO dto) throws Exception {
        if(userRepository.findUserByEmail(dto.email()).isPresent()) {
            throw new Exception("User already exists");
        }
        User user = new User();
        user.setName(dto.name());
        user.setForename(dto.forename());
        user.setEmail(dto.email());
        user.setBdate(dto.bdate());
        user.setPassword(cryptPasswordEncoder.encode(dto.password()));
        userRepository.save(user);
    }
}
