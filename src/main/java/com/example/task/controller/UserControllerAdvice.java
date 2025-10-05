package com.example.task.controller;

import com.example.task.dto.ErrorDto;
import com.example.task.exception.UserNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class UserControllerAdvice {

    @ExceptionHandler(value = UserNotFoundException.class)
    public ResponseEntity<ErrorDto> userNotFoundException(UserNotFoundException e) {
        return ResponseEntity.ok(
                ErrorDto
                        .builder()
                        .message(e.getMessage())
                        .error("UserNotFoundException")
                        .status(HttpStatus.NOT_FOUND)
                        .timestamp(Instant.now())
                        .build()
        );
    }
}
