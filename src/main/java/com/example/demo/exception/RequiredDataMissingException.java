package com.example.demo.exception;

public class RequiredDataMissingException extends RuntimeException {
    public RequiredDataMissingException(String message) {
        super(message);
    }
}
