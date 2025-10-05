package com.example.task.dto;

public record UpdateTaskRequest(String title, String description, Boolean completed) {
}
