package com.connect.active.service.interface_;
import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;

public interface UserService {
    boolean loginUser(LoginUserDTO user);
    boolean registerUser(RegisterUserDTO user);
    void logOutUser(String name);
}
