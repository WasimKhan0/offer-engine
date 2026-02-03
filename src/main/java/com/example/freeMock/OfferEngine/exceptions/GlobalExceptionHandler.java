package com.example.freeMock.OfferEngine.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.lang.reflect.UndeclaredThrowableException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException ex) {
         ErrorResponse errorResponse = new ErrorResponse(
                ex.getErrorCode(),
                ex.getMessage(),
                ex.getUserMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        // Check if the cause is BusinessException
        Throwable cause = ex.getCause();
        if (cause instanceof BusinessException) {
            return handleBusinessException((BusinessException) cause);
        }

        ErrorResponse errorResponse = new ErrorResponse(
                "GEN-0000",
                "Internal server error: " + ex.getMessage(),
                "Something went wrong. Please try again later."
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }


    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(IllegalArgumentException ex) {

        ErrorResponse errorResponse = new ErrorResponse(
                "ILLEGAL_ARG",
                ex.getMessage(),
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(UndeclaredThrowableException.class)
    public ResponseEntity<ErrorResponse> handleUndeclaredThrowable(UndeclaredThrowableException ex) {
        log.error("UndeclaredThrowableException caught", ex);

        Throwable cause = ex.getCause();
        if (cause instanceof BusinessException) {
            return handleBusinessException((BusinessException) cause);
        }

        return handleGenericException(new Exception(cause));
    }

}