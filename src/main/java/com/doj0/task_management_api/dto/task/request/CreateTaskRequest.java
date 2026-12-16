package com.doj0.task_management_api.dto.task.request;

import java.time.LocalDate;

import com.doj0.task_management_api.domain.enums.TaskPriority;
import com.doj0.task_management_api.domain.enums.TaskStatus;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreateTaskRequest {

    @NotBlank(message = "Task title cannot be blank")
    @Size(min = 2, max = 150, message = "Task title must be between 2 and 150 characters")
    private String title;
    
    @Size(max = 500, message = "Task description cannot exceed 500 characters")
    private String description;
    
    private TaskPriority priority = TaskPriority.LOW;
    
    private TaskStatus status = TaskStatus.PENDING;
    
    @FutureOrPresent(message = "Due date cannot be in the past")
    private LocalDate dueDate;
}
