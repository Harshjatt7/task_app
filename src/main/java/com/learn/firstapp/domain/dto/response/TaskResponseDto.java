package com.learn.firstapp.domain.dto.response;

import com.learn.firstapp.domain.entity.TaskPriority;
import com.learn.firstapp.domain.entity.TaskStatus;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public record TaskResponseDto(
        UUID id,
        String title,
        String description,
        LocalDate dueDate,
        TaskPriority priority,
        TaskStatus status,
        Instant createdOn,
        Instant updatedOn
) {
}
