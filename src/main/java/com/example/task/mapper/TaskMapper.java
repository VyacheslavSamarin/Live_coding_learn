package com.example.task.mapper;

import com.example.task.dto.CreateTaskRequest;
import com.example.task.dto.TaskResponse;
import com.example.task.dto.UpdateTaskRequest;
import com.example.task.entity.TaskEntity;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    public TaskEntity toEntity(CreateTaskRequest createTaskRequest) {
        TaskEntity taskEntity = new TaskEntity();
        taskEntity.setDescription(createTaskRequest.description());
        taskEntity.setTitle(createTaskRequest.title());
        return taskEntity;
    }

    public TaskEntity updateTaskEntity(UpdateTaskRequest updateTaskRequest, TaskEntity taskEntity) {
        if (updateTaskRequest.completed() != null) {
            taskEntity.setCompleted(updateTaskRequest.completed());
        }
        if (updateTaskRequest.title() != null) {
            taskEntity.setTitle(updateTaskRequest.title());
        }
        if (updateTaskRequest.description() != null) {
            taskEntity.setDescription(updateTaskRequest.description());
        }
        return taskEntity;
    }

    public TaskResponse toResponse(TaskEntity taskEntity) {
        return new TaskResponse(taskEntity.getId(), taskEntity.getTitle(), taskEntity.getDescription(), taskEntity.getCompleted());
    }
}
