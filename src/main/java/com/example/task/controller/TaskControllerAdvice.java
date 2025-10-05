package com.example.task.controller;

import com.example.task.dto.ErrorDto;
import com.example.task.exception.TaskNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class TaskControllerAdvice {

    @ExceptionHandler(value = TaskNotFoundException.class)
    public ResponseEntity<ErrorDto> taskNotFoundExceptionHandler(TaskNotFoundException e) {
        ErrorDto errorDto = new ErrorDto(
                e.getMessage(), Instant.now(), "Task not found exception", HttpStatus.NOT_FOUND
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorDto);
    }
}
