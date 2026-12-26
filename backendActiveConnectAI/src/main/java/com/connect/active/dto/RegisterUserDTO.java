package com.connect.active.dto;

import lombok.AllArgsConstructor;

import java.util.Date;

@AllArgsConstructor
public class RegisterUserDTO {
        private String name;
        private String forename;
        private String email;
        private String password;
        private Date bdate;
}
