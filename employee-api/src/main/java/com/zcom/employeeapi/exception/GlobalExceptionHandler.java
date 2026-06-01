package com.zcom.employeeapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Custom exception
    @ExceptionHandler(
            EmployeeNotFoundException.class)
    public ResponseEntity<?> handleNotFound(
            EmployeeNotFoundException ex) {

        Map<String, Object> error =
                new HashMap<>();

        error.put("timestamp",
                LocalDateTime.now());

        error.put("status", 404);

        error.put("message",
                ex.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(error);
    }

    // Validation exception
    @ExceptionHandler(
            MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors =
                new HashMap<>();

        ex.getBindingResult()
          .getFieldErrors()
          .forEach(error ->

                  errors.put(
                          error.getField(),
                          error.getDefaultMessage()
                  )
          );

        return ResponseEntity
                .badRequest()
                .body(errors);
    }
}