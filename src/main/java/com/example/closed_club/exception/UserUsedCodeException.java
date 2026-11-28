package com.example.closed_club.exception;

public class UserUsedCodeException extends RuntimeException {
    public UserUsedCodeException(String message) {
        super(message);
    }
}
