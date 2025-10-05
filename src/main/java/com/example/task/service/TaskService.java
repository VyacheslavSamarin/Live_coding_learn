package com.example.task.service;

import com.example.task.dto.CreateTaskRequest;
import com.example.task.dto.TaskResponse;
import com.example.task.dto.UpdateTaskRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TaskService {
    Page<TaskResponse> findAllTasks(Pageable pageable);

    void updateTask(UpdateTaskRequest updateTaskRequest, Long id);

    void deleteTask(Long id);

    TaskResponse findTaskById(Long id);

    TaskResponse createTask(CreateTaskRequest createTaskRequest);
}
