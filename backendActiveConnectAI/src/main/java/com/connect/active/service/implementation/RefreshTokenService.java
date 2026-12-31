package com.connect.active.service.implementation;

import com.connect.active.dto.AuthRecord;
import com.connect.active.entities.RefreshToken;
import com.connect.active.entities.User;
import com.connect.active.repo.RefreshTokenRepository;
import com.connect.active.repo.UserRepository;
import com.connect.active.service.interface_.RefreshTokenInterface;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
public class RefreshTokenService implements RefreshTokenInterface {

    @Value("${jwt.refreshExpirationMs}")
    private Long refreshTokenDuration;
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    @Autowired
    private  UserRepository userRepository;
    @Autowired
    JWTService jwtService;
    public AuthRecord createTokens(String email)
    {
        User user = userRepository.findUserByEmail(email).orElseThrow();
        return new AuthRecord(jwtService.generateToken(email), createRefreshToken(user).getToken());
    }

    @Override
    public RefreshToken createRefreshToken(User user) {
        var token = new RefreshToken();
        token.setUser(user);
        token.setExpiryDate(Instant.now().plusMillis(refreshTokenDuration));
        token.setToken(UUID.randomUUID().toString());
        return refreshTokenRepository.save(token);
    }

    @Override
    public boolean isTokenExpired(RefreshToken token) {
        return token.getExpiryDate().isBefore(Instant.now());
    }

    @Transactional
    @Override
    public void deleteAllForUser(String email) {
        refreshTokenRepository.deleteByUserEmail(email);
    }
}
