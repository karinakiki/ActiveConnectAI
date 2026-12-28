package com.connect.active.service.interface_;

import com.connect.active.config.EmailDetails;
import com.connect.active.utils.EmailEnum;
import jakarta.mail.MessagingException;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;

public interface EmailService {
    String sendSimpleMail(EmailDetails details);
    String sendEmail(EmailEnum type) throws IOException;
    String sendMail(EmailEnum type, String to) throws IOException, NoSuchAlgorithmException;
    String sendMailWithAttachment(EmailDetails details);
    String sendMail(EmailEnum type, String to, String subject, String text) throws IOException, NoSuchAlgorithmException;
    void sendMailCode(EmailEnum emailEnum, String email, String code) throws MessagingException, UnsupportedEncodingException;
}
