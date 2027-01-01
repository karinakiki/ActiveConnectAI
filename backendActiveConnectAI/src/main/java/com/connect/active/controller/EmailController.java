package com.connect.active.controller;

import com.connect.active.config.EmailDetails;
import com.connect.active.service.interface_.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
}
