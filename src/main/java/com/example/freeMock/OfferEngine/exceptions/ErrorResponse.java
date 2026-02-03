package com.example.freeMock.OfferEngine.exceptions;

import java.util.Date;

public class ErrorResponse {
    private   String errorCode;
    private String errorMessage;
    private String userMessage;
    private Date timestamp;

    public ErrorResponse(String errorCode, String errorMessage, String userMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.userMessage = userMessage;
        this.timestamp = new Date();
    }
    // Add these getters
    public String getErrorCode() { return errorCode; }
    public String getErrorMessage() { return errorMessage; }
    public String getUserMessage() { return userMessage; }
    public Date getTimestamp() { return timestamp; }
 }
