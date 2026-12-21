package com.connect.active.service.implementation;

import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.service.interface_.UserService;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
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
}
