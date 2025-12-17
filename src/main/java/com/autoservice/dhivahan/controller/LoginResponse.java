package com.autoservice.dhivahan.controller;

import lombok.Data;

@Data
public class LoginResponse {

    private String status;
    private String message;
    private Long ownerId;
    private String chassisNumber;

    public LoginResponse(String status, String message, Long ownerId, String chassisNumber) {
        this.status = status;
        this.message = message;
        this.ownerId = ownerId;
        this.chassisNumber = chassisNumber;
    }

    // getters & setters
}
