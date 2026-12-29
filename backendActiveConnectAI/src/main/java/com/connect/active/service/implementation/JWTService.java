package com.connect.active.service.implementation;

import com.connect.active.entities.User;
import com.connect.active.utils.SystemPrompt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.antlr.v4.runtime.BaseErrorListener;
import org.springframework.stereotype.Service;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JWTService {
    private String key;
    private JWTService() throws NoSuchAlgorithmException {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("HmacSHA256");
        SecretKey sk = keyGenerator.generateKey();
        key = Base64.getEncoder().encodeToString(sk.getEncoded());
    }
    public String generateToken(String username)
    {
        Map<String, Object> claimed  = new HashMap<>();
        return Jwts.builder()
                .claims()
                .add(claimed)
                .subject(username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+1000*60*60))
                .and()
                .signWith(keyGenerator())
                .compact();
    }

    private Key keyGenerator() {
        byte[] keyBytes = Base64.getDecoder().decode(key);
                return Keys.hmacShaKeyFor(keyBytes);
    }
}
