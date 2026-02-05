package com.example.demo.exception;

import com.example.demo.model.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.ResourceAccessException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceAccessException.class)
    public ResponseEntity<ApiResponse> handleTimeoutException(
            ResourceAccessException ex) {

        ApiResponse response = new ApiResponse(
                false,
                "Request timed out. Please try again later.",
                null
        );

        return new ResponseEntity<>(
                response,
                HttpStatus.GATEWAY_TIMEOUT
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleGenericException(
            Exception ex) {

        ApiResponse response = new ApiResponse(
                false,
                "Something went wrong. Please try again.",
                null
        );

        return new ResponseEntity<>(
                response,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}
