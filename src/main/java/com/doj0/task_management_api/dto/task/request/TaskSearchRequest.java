package com.doj0.task_management_api.dto.task.request;

import java.time.LocalDate;

import org.springframework.data.domain.Sort;

import com.doj0.task_management_api.domain.enums.TaskPriority;
import com.doj0.task_management_api.domain.enums.TaskStatus;
import com.doj0.task_management_api.domain.enums.sorting.TaskSortField;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TaskSearchRequest {

    private String keyword; 

    private TaskPriority priority;

    private TaskStatus status;

    private LocalDate dueDateFrom;

    private LocalDate dueDateTo;

    private TaskSortField sortBy = TaskSortField.CREATED_AT; 

    private Sort.Direction direction = Sort.Direction.DESC;

    private Integer page = 0; 
    
    private Integer size = 10; 
}
