package com.doj0.task_management_api.domain.enums.sorting;

public enum TaskSortField {
    TITLE("title"), 
    DUE_DATE("dueDate"),
    CREATED_AT("createdAt");

    private String property; 
    
    TaskSortField(
        String property
    ) {
        this.property = property;
    }

    public String getProperty() {
        return property;
    }
}
