package com.autoservice.dhivahan.model;

import lombok.Data;

@Data
public class FailureResult {

    private FailureType failureType;
    private String severity;
    private String message;

    public FailureResult(FailureType failureType, String severity, String message) {
        this.failureType = failureType;
        this.severity = severity;
        this.message = message;
    }

    // getters & setters
}
