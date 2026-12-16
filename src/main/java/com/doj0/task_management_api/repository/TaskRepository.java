package com.doj0.task_management_api.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.doj0.task_management_api.domain.model.Task;

public interface TaskRepository 
    extends JpaRepository<Task, UUID>,
    JpaSpecificationExecutor<Task> {}
