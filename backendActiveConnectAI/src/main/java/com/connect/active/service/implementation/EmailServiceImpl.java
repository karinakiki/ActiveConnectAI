package com.connect.active.service.implementation;

import com.connect.active.config.EmailDetails;
import com.connect.active.service.interface_.EmailService;
import com.connect.active.utils.EmailEnum;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;

import static com.connect.active.utils.SecureRandomNumberGenerator.generateSecureRandom;
@Service
public class EmailServiceImpl implements EmailService {
    @Autowired
    private JavaMailSender javaMailSender;
    @Value("${spring.mail.username}")
    private String sender;

    @Override
    public String sendSimpleMail(EmailDetails details) {
        return "";
    }

    @Override
    public String sendEmail(EmailEnum type) throws IOException {
        return "";
    }

    @Override
    public String sendMail(EmailEnum type, String to) throws IOException, NoSuchAlgorithmException {
        System.out.println(1);
        EmailTemplateService templateService = new EmailTemplateService(new ObjectMapper());
        System.out.println(2);
        EmailDetails details = templateService.build(type,to);

        try {
            MimeMessage mailMessage = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mailMessage, true, "UTF-8");

            helper.setFrom(sender, "Active Connect");
            helper.setTo(details.getRecipient());
            helper.setSubject(details.getSubject());
            helper.setText(details.getMsgBody(), details.getHtml());

            System.out.println(details);

            javaMailSender.send(mailMessage);
            return "Mail sent";

        }catch (Exception e) {

            return e.getMessage();
        }
    }

    @Override
    public String sendMailWithAttachment(EmailDetails details) {
        return "";
    }

}
