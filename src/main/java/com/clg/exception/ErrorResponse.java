package com.clg.exception;

import lombok.Getter;
import lombok.AllArgsConstructor;

import java.time.Instant;
import java.util.Map;

@Getter
@AllArgsConstructor
public class ErrorResponse {

    private Instant timestamp;

    private int status;

    private String error;

    private String message;

    private String path;

    private Map<String , String> errors;

    public ErrorResponse(
            Instant timestamp,
            int status,
            String error,
            String message,
            String path
    ){
        this(timestamp, status, error, message, path, null);
    }
}