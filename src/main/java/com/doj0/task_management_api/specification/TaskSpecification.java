package com.doj0.task_management_api.specification;

import java.time.LocalDate;

import org.springframework.data.jpa.domain.Specification;

import com.doj0.task_management_api.domain.enums.TaskPriority;
import com.doj0.task_management_api.domain.enums.TaskStatus;
import com.doj0.task_management_api.domain.model.Task;

public class TaskSpecification {

    public static Specification<Task> hasStatus(TaskStatus status) {
        return (root, query, cb) -> 
            cb.equal(root.get("status"), status);
    }

    public static Specification<Task> hasPriority(TaskPriority priority) {
        return (root, query, cb) -> 
            cb.equal(root.get("priority"), priority);
    }

    public static Specification<Task> containsKeyword(String keyword) {
        return (root, query, cb) -> {
            String pattern = "%" + keyword.toLowerCase() + "%";
        
            return cb.or(
                cb.like(cb.lower(root.get("title")), pattern),
                cb.like(cb.lower(root.get("description")), pattern)
            );
        };
          
    }

    public static Specification<Task> dueDateFrom(LocalDate date) {
        return (root, query, cb) -> 
            cb.greaterThanOrEqualTo(root.get("duedate"), date);
    }

    public static Specification<Task> dueDateTo(LocalDate date) {
        return (root, query, cb) -> 
            cb.lessThanOrEqualTo(root.get("duedate"), date);
    }
}
