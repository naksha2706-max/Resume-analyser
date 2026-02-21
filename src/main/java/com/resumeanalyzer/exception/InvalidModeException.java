package com.resumeanalyzer.exception;

public class InvalidModeException extends RuntimeException {
    public InvalidModeException(String message) {
        super(message);
    }
    
    public InvalidModeException(String message, Throwable cause) {
        super(message, cause);
    }
}
