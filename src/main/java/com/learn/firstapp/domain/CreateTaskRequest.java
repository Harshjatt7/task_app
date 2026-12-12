package com.learn.firstapp.domain;

import com.learn.firstapp.domain.entity.TaskPriority;

import java.time.LocalDate;

public record CreateTaskRequest(
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority

) {
}
