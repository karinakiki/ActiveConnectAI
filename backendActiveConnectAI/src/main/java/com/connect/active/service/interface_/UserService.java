package com.connect.active.service.interface_;
import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.entities.User;
import com.connect.active.repo.UserRepository;

public interface UserService {
    boolean loginUser(LoginUserDTO user);
    boolean registerUser(RegisterUserDTO user);
    void logOutUser(String name);
    User getUserData(String name);
    User addUser(RegisterUserDTO user);
}
