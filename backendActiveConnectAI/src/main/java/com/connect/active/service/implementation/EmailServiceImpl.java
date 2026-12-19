package com.connect.active.service.implementation;

import com.connect.active.config.EmailDetails;
import com.connect.active.service.interface_.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {
    @Autowired
    private JavaMailSender javaMailSender;
    @Value("${spring.mail.username}")
    private String sender;
    @Override
    public String sendSimpleMail(EmailDetails details) {
        try {
            System.out.println(sender);
            SimpleMailMessage mailMessage = new SimpleMailMessage();

            for(var recipient: details.getRecipient()) {

                mailMessage.setFrom(sender);
                mailMessage.setTo(recipient);
                mailMessage.setText(details.getMsgBody());
                mailMessage.setSubject(details.getSubject());
                System.out.println(mailMessage);
                javaMailSender.send(mailMessage);
            }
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
