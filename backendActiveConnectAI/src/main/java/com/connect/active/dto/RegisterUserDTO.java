package com.connect.active.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;

public record RegisterUserDTO(
        String name,
        String forename,
        String email,
        String password,
        LocalDate bdate,
        String verifyCode
) {}
