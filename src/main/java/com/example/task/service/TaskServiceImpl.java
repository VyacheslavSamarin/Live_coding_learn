package com.example.task.service;

import com.example.task.dto.CreateTaskRequest;
import com.example.task.dto.TaskResponse;
import com.example.task.dto.UpdateTaskRequest;
import com.example.task.entity.TaskEntity;
import com.example.task.exception.TaskNotFoundException;
import com.example.task.mapper.TaskMapper;
import com.example.task.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    @Override
    public Page<TaskResponse> findAllTasks(Pageable pageable) {
        return taskRepository.findAll(pageable).map(taskMapper::toResponse);
    }

    @Override
    @Transactional
    @CacheEvict("tasks")
    public void updateTask(UpdateTaskRequest updateTaskRequest, Long id) {
        TaskEntity entity = taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task with this id not found"));
        taskMapper.updateTaskEntity(updateTaskRequest, entity);
        taskRepository.save(entity);
    }


    @Override
    public void deleteTask(Long id) {
        if (taskRepository.existsById(id)) {
            taskRepository.deleteById(id);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    @Cacheable("tasks")
    public TaskResponse findTaskById(Long id) {
        return taskMapper.toResponse(taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException("Task with this id not found")));
    }

    @Override
    public TaskResponse createTask(CreateTaskRequest createTaskRequest) {
        return taskMapper.toResponse(taskRepository.save(taskMapper.toEntity(createTaskRequest)));
    }
}
