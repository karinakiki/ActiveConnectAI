package com.connect.active.repo;

import com.connect.active.entities.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.lang.ref.Reference;
import java.util.Optional;

@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Long> {
   Optional<RefreshToken> findByToken(String requestToken);

    void deleteByUserEmail(String name);
}
