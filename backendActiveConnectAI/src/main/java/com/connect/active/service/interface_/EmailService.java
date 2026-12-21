package com.connect.active.service.interface_;

import com.connect.active.config.EmailDetails;
import com.connect.active.dto.CodeMailDTO;
import com.connect.active.utils.EmailEnum;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;

public interface EmailService {
    String sendSimpleMail(EmailDetails details);
    String sendEmail(EmailEnum type) throws IOException;
    String sendMail(EmailEnum type, String to) throws IOException, NoSuchAlgorithmException;
    String sendMailWithAttachment(EmailDetails details);

}
