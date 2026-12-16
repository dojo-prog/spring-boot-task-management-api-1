package com.doj0.task_management_api.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.doj0.task_management_api.domain.model.Task;
import com.doj0.task_management_api.dto.task.request.CreateTaskRequest;
import com.doj0.task_management_api.dto.task.request.TaskSearchRequest;
import com.doj0.task_management_api.dto.task.request.UpdateTaskRequest;
import com.doj0.task_management_api.exception.custom.TaskNotFoundException;
import com.doj0.task_management_api.mapper.task.TaskMapper;
import com.doj0.task_management_api.repository.TaskRepository;
import com.doj0.task_management_api.specification.TaskSpecification;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public Page<Task> getTasks(
        TaskSearchRequest request 
    ) {

        Specification<Task> spec =
            (root, query, cb) -> cb.conjunction();

        if (request.getKeyword() != null && 
            !request.getKeyword().isBlank()
        ) {
            spec = spec.and(
                TaskSpecification.containsKeyword(request.getKeyword())
            );
        }

        if (request.getPriority() != null) {
            spec = spec.and(
                TaskSpecification.hasPriority(request.getPriority())
            );
        }

        if (request.getStatus() != null) {
            spec = spec.and(
                TaskSpecification.hasStatus(request.getStatus())
            );
        }

        if (request.getDueDateFrom() != null) {
            spec = spec.and(
                TaskSpecification.dueDateFrom(request.getDueDateFrom())
            );
        }

        if (request.getDueDateTo() != null) {
            spec = spec.and(
                TaskSpecification.dueDateTo(request.getDueDateTo())
            );
        }

        Pageable pageable = PageRequest.of(
            request.getPage(), 
            request.getSize(), 
            Sort.by(
                request.getDirection(),
                request.getSortBy().getProperty()
            )
        );

        return taskRepository.findAll(spec, pageable);
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public Task getTaskById(UUID id) {
        return taskRepository.findById(id)
            .orElseThrow(() ->
                new TaskNotFoundException()
            );
    }

    public Task createTask(
        CreateTaskRequest request
    ) {
        Task task = taskMapper.toEntity(request);

        task.setId(UUID.randomUUID());
        task.setCreatedAt(Instant.now());
        task.setUpdatedAt(Instant.now());

        return taskRepository.save(task);
    }

    public Task updateTask(
        UUID id,
        UpdateTaskRequest request
    ) {
        Task task = taskRepository.findById(id)
            .orElseThrow(() ->
                new TaskNotFoundException()
            );

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setPriority(request.getPriority());
        task.setStatus(request.getStatus());
        task.setDueDate(request.getDueDate());
        
        task.setUpdatedAt(Instant.now());

        return taskRepository.save(task);
    }

    public void deleteTask(
        UUID id
    ) {
        if (!taskRepository.findById(id)
            .isPresent()
        ) {
            throw new TaskNotFoundException();
        }

        taskRepository.deleteById(id);
    }
}
