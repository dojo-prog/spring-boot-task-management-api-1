package com.doj0.task_management_api.mapper.task;

import org.springframework.stereotype.Component;

import com.doj0.task_management_api.domain.model.Task;
import com.doj0.task_management_api.dto.task.request.CreateTaskRequest;
import com.doj0.task_management_api.dto.task.response.TaskResponse;

@Component
public class TaskMapper {

    public Task toEntity(
        CreateTaskRequest dto
    ) {
        
        return Task.builder()
            .title(dto.getTitle())
            .description(dto.getDescription())
            .priority(dto.getPriority())
            .status(dto.getStatus())
            .dueDate(dto.getDueDate())
            .build();
    }

    public TaskResponse toResponse(
        Task task 
    ) {

        return new TaskResponse(
            task.getId(),
            task.getTitle(),
            task.getDescription(),
            task.getPriority(),
            task.getStatus(),
            task.getDueDate(), 
            task.getCreatedAt(),
            task.getUpdatedAt()
        );
    }

}
