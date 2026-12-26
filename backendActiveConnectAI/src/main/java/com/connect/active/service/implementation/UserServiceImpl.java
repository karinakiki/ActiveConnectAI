package com.connect.active.service.implementation;

import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.entities.User;
import com.connect.active.repo.UserRepository;
import com.connect.active.service.interface_.UserService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;
    @Override
    public boolean loginUser(LoginUserDTO user) {
        BCrypt crypt = new BCrypt();

        return false;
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
}
