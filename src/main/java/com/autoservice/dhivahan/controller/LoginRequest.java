package com.autoservice.dhivahan.controller;

import lombok.Data;

import java.time.LocalDate;

@Data

public class LoginRequest {
    private String chassisNumber;
    private LocalDate dob;

    // getters & setters
}
