package com.doj0.task_management_api.exception;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.doj0.task_management_api.dto.ErrorResponse;
import com.doj0.task_management_api.exception.custom.TaskNotFoundException;
import com.doj0.task_management_api.exception.db.DatabaseExceptionTranslator;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final DatabaseExceptionTranslator dbExceptionTranslator; 

    // Custom Exceptions

    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleTaskNotFoundException(
        TaskNotFoundException ex,
        HttpServletRequest request
    ) {

        HttpStatus status = HttpStatus.NOT_FOUND;

        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            status.value(),
            status.getReasonPhrase(),
            ex.getMessage(),
            request.getRequestURI()
        );

        return ResponseEntity.status(status).body(error);
    }

    // Validation Exception

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(
        MethodArgumentNotValidException ex,
        HttpServletRequest request
    ) { 

        HttpStatus status = HttpStatus.BAD_REQUEST;

        String message = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error -> 
                error.getField() + ": " + error.getDefaultMessage()
            )
            .collect(Collectors.joining(", "));

        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            status.value(),
            status.getReasonPhrase(),
            message,
            request.getRequestURI()
        );

        return ResponseEntity.status(status).body(error);
    }

    // Database Constraint Exception

    @ExceptionHandler(DataIntegrityViolationException.class) 
    public ResponseEntity<ErrorResponse> handleDataIntegrityVolation(
        DataIntegrityViolationException ex,
        HttpServletRequest request
    ) {

        RuntimeException translated = dbExceptionTranslator.translate(ex);
        
        HttpStatus status = HttpStatus.BAD_REQUEST; 

        ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            status.value(), 
            status.getReasonPhrase(),
            translated.getMessage(),
            request.getRequestURI()
        );

        return ResponseEntity.status(status).body(error);
    }

}
