package com.connect.active.service.implementation;

import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.entities.User;
import com.connect.active.repo.UserRepository;
import com.connect.active.service.interface_.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;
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
    public void logOutUser(String name) {

    }
    @Override
    public User getUserData(String name)
    {
        return userRepository.findUserByName(name).orElseThrow(()->new EntityNotFoundException("User not found: " + name));
    }

    @Override
    public User addUser(RegisterUserDTO dto) {
        User user = new User();
        user.setName(dto.name());
        user.setForename(dto.forename());
        user.setEmail(dto.email());
        user.setBdate(dto.bdate());
        user.setPassword(cryptPasswordEncoder.encode(dto.password()));
        userRepository.save(user);
        return user;
    }
}
