package com.example.freeMock.OfferEngine.exceptions;

public class BusinessException extends RuntimeException {
    private final String errorCode;
    private final String userMessage;
    private final Object metaData;

    public BusinessException(String errorCode, String message, String userMessage) {
        this(errorCode, message, userMessage, null);
    }

    public BusinessException(String errorCode, String message, String userMessage, Object metaData) {
        super(message);
        this.errorCode = errorCode;
        this.userMessage = userMessage;
        this.metaData = metaData;
    }

    public String getErrorCode() { return errorCode; }
    public String getUserMessage() { return userMessage; }
    public Object getMetaData() { return metaData; }
}