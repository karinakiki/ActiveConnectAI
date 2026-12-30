package com.connect.active.dto;

import java.time.LocalDate;

public record ProfileDTO(String name, String lastname, String email, LocalDate bdate) {}

