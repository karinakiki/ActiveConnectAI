package com.connect.active.service.implementation;

import com.connect.active.entities.VerificationCode;
import com.connect.active.repo.VerificationCodeRepository;
import com.connect.active.service.interface_.EmailService;
import com.connect.active.utils.EmailEnum;
import com.connect.active.utils.SecureRandomNumberGenerator;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
@RequiredArgsConstructor
public class VerificationService {
    private final VerificationCodeRepository repo;
    private final BCryptPasswordEncoder encoder;
    private final EmailService emailService;


    public void sendCode(String email) throws NoSuchAlgorithmException, MessagingException, UnsupportedEncodingException {
        String code = String.format("%06d",SecureRandomNumberGenerator.generateSecureRandom());
        VerificationCode entity = repo.findById(email).orElse(null);
        assert entity != null;
        repo.delete(entity);
        repo.save(new VerificationCode(email, encoder.encode(code), Instant.now().plus(10, ChronoUnit.MINUTES), 0));
        emailService.sendMailCode(EmailEnum.VERIFY_CODE, email, code);
    }
    public boolean verify(String email, String code)
    {
        VerificationCode saved  = repo.findById(email).orElse(null);
        if(saved==null || code == null || saved.getExpiresAt().isBefore(Instant.now()))
        {
            return false;
        }
        if(!encoder.matches(code, saved.getCodeHash()))
        {
            repo.save(saved);
            return false;
        }
        repo.delete(saved);
        return true;
    }
}
