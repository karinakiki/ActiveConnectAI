package com.connect.active.service.interface_;
import com.connect.active.dto.LoginUserDTO;
import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.entities.User;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public interface UserService {
    boolean loginUser(LoginUserDTO user);
    boolean registerUser(RegisterUserDTO user);
    ResponseEntity<?> logOutUser(Map<String, String> payload);
    User getUserData(String name);
    void addUser(RegisterUserDTO user) throws Exception;
}
