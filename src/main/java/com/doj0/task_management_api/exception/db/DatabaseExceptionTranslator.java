package com.doj0.task_management_api.exception.db;

import org.postgresql.util.PSQLException;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Component;

@Component
public class DatabaseExceptionTranslator {

    public RuntimeException translate(
        DataIntegrityViolationException ex
    ) {

        Throwable cause = ex.getMostSpecificCause();

        if (cause instanceof PSQLException pgException) {

            String constraint = pgException
                .getServerErrorMessage()
                .getConstraint();

            return switch (constraint != null ? constraint : "") {

                case "chk_task_priority" -> 
                    new IllegalArgumentException(
                        "Invalid task priority"
                    );

                case "chk_task_status" -> 
                    new IllegalArgumentException(
                        "Invalid task status"
                    );

                default -> 
                    new IllegalArgumentException(
                        "A database constraint was violated"
                    );
            };
        }

        return new IllegalArgumentException(
            "A database constraint was violated"
        );
    }
}
