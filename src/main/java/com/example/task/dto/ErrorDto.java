package com.example.task.dto;

import lombok.Builder;
import org.springframework.http.HttpStatus;

import java.time.Instant;

@Builder
public record ErrorDto(String message, Instant timestamp, String error, HttpStatus status) {
}
