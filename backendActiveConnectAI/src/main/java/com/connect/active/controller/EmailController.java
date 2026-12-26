package com.connect.active.controller;

import com.connect.active.config.EmailDetails;
import com.connect.active.service.interface_.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;

import static com.connect.active.utils.EmailEnum.VERIFY_CODE;
record SendCodeRequest(String to) {}
@RestController
@RequestMapping("/public")
public class EmailController {
    @Autowired
    private EmailService emailService;
    @PostMapping("/sendMail")
    public String sendMail(@RequestBody EmailDetails details)
    {

        return emailService.sendSimpleMail(details);
    }
    @PostMapping("/sendMailCode")
    public String sendEmailCode(@RequestBody SendCodeRequest request) throws IOException, NoSuchAlgorithmException {
        System.out.println("request accepted");
        return emailService.sendMail(VERIFY_CODE, request.to());
    }
}
