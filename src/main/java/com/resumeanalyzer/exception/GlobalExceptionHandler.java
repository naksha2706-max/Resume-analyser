package com.resumeanalyzer.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UnsupportedFormatException.class)
    public ResponseEntity<Map<String, Object>> handleUnsupportedFormat(UnsupportedFormatException ex) {
        log.warn("Unsupported file format: {}", ex.getMessage());
        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "UNSUPPORTED_FORMAT",
                "Please upload a PDF or DOCX file",
                ex.getMessage()
        );
    }

    @ExceptionHandler(CorruptedFileException.class)
    public ResponseEntity<Map<String, Object>> handleCorruptedFile(CorruptedFileException ex) {
        log.warn("Corrupted file: {}", ex.getMessage());
        return buildErrorResponse(
                HttpStatus.BAD_REQUEST,
                "CORRUPTED_FILE",
                "The file appears to be corrupted. Please try re-saving and uploading again",
                ex.getMessage()
        );
    }

    @ExceptionHandler(ParsingException.class)
    public ResponseEntity<Map<String, Object>> handleParsingError(ParsingException ex) {
        log.error("Parsing error: {}", ex.getMessage(), ex);
        return buildErrorResponse(
                HttpStatus.UNPROCESSABLE_ENTITY,
                "PARSING_ERROR",
                "We couldn't read your resume. Please ensure it's not password-protected or image-based",
                ex.getMessage()
        );
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, Object>> handleIllegalState(IllegalStateException ex) {
        log.error("Configuration error: {}", ex.getMessage(), ex);
        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "CONFIGURATION_ERROR",
                "Service configuration error. Please contact support",
                ex.getMessage()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGenericError(Exception ex) {
        log.error("Unexpected error", ex);
        return buildErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "INTERNAL_ERROR",
                "An unexpected error occurred. Please try again",
                ex.getMessage()
        );
    }

    private ResponseEntity<Map<String, Object>> buildErrorResponse(
            HttpStatus status,
            String errorCode,
            String userMessage,
            String technicalMessage
    ) {
        Map<String, Object> errorResponse = new HashMap<>();
        errorResponse.put("timestamp", Instant.now().toString());
        errorResponse.put("status", status.value());
        errorResponse.put("error", status.getReasonPhrase());
        errorResponse.put("errorCode", errorCode);
        errorResponse.put("message", userMessage);
        errorResponse.put("technicalDetails", technicalMessage);

        return new ResponseEntity<>(errorResponse, status);
    }
}
