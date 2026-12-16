package com.doj0.task_management_api.dto.task.response;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

import com.doj0.task_management_api.domain.enums.TaskPriority;
import com.doj0.task_management_api.domain.enums.TaskStatus;

public record TaskResponse(
    UUID id, 
    String title, 
    String description, 
    TaskPriority priority,
    TaskStatus status, 
    LocalDate dueDate, 
    Instant createdAt,
    Instant updatedAt
) {}
