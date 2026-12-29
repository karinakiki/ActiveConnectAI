package com.connect.active.repo;

import com.connect.active.dto.RegisterUserDTO;
import com.connect.active.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findUserByName(String name);
    Optional<User> findUserByEmail(String email);
    User findUserById(Long id);
}
