package com.learn.firstapp.domain;

import com.learn.firstapp.domain.entity.TaskPriority;
import com.learn.firstapp.domain.entity.TaskStatus;

import java.time.LocalDate;

public record UpdateTaskRequest(
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority,
        TaskStatus status
) {
}
