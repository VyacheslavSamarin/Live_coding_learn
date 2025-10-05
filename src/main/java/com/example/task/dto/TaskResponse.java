package com.example.task.dto;

public record TaskResponse(Long id, String title, String description, Boolean completed) {
}
