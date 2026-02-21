package com.resumeanalyzer.exception;

public class EmptyDescriptionException extends RuntimeException {
    public EmptyDescriptionException(String message) {
        super(message);
    }
    
    public EmptyDescriptionException(String message, Throwable cause) {
        super(message, cause);
    }
}
