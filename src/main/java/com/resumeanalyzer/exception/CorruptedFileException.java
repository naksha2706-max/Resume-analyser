package com.resumeanalyzer.exception;

public class CorruptedFileException extends RuntimeException {
    public CorruptedFileException(String message) {
        super(message);
    }
    
    public CorruptedFileException(String message, Throwable cause) {
        super(message, cause);
    }
}
