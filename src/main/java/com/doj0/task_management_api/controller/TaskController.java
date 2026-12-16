package com.doj0.task_management_api.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.doj0.task_management_api.dto.task.request.CreateTaskRequest;
import com.doj0.task_management_api.dto.task.request.TaskSearchRequest;
import com.doj0.task_management_api.dto.task.request.UpdateTaskRequest;
import com.doj0.task_management_api.dto.task.response.TaskResponse;
import com.doj0.task_management_api.mapper.task.TaskMapper;
import com.doj0.task_management_api.service.TaskService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
@Slf4j
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper taskMapper;

    @GetMapping
    public ResponseEntity<Page<TaskResponse>> getTasks(
        @Valid @ModelAttribute TaskSearchRequest request
    ) {
      
        log.debug(request.getPage().toString());
        log.debug(request.getSize().toString());

        Page<TaskResponse> tasks = taskService
            .getTasks(request)
            .map(taskMapper::toResponse);

        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/all")
    public ResponseEntity<List<TaskResponse>> getAllTasks() {
        List<TaskResponse> tasks = taskService
            .getAllTasks()
            .stream()
            .map(taskMapper::toResponse)
            .toList();

        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> getTaskById(
        @PathVariable UUID id
    ) {
        return ResponseEntity.ok(
            taskMapper.toResponse(
                taskService.getTaskById(id)
            )
        );
    }

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(
        @Valid @RequestBody CreateTaskRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(
                taskMapper.toResponse(
                    taskService.createTask(request)
                )
            );
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> updateTask(
        @PathVariable UUID id,
        @Valid @RequestBody UpdateTaskRequest request
    ) {
        return ResponseEntity.ok(
            taskMapper.toResponse(
                taskService.updateTask(id, request)
            )
        );
    }

    @DeleteMapping("/{id}") 
    public ResponseEntity<Void> deleteTaskById(
        @PathVariable UUID id
    ) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
