package com.learn.firstapp.domain.dto.request;

import com.learn.firstapp.domain.entity.TaskPriority;
import com.learn.firstapp.domain.entity.TaskStatus;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;

public record UpdateTaskRequestDto(
        @NotBlank(message = ERROR_MESSAGE_TITLE_LENGTH)
        @Length(min = 3, max = 255, message = ERROR_MESSAGE_TITLE_LENGTH)
        String title,
        @Length(max = 1000, message = ERROR_MESSAGE_DESCRIPTION_LENGTH)
        @Nullable
        String description,
        @FutureOrPresent(message = ERROR_MESSAGE_DUE_DATE_FUTURE)
        @Nullable
        LocalDate dueDate,
        @NotNull(message = ERROR_MESSAGE_TASK_PRIORITY)
        TaskPriority priority,
        @NotNull(message = ERROR_MESSAGE_STATUS_PRIORITY)
        TaskStatus status
) {
    private static final String ERROR_MESSAGE_TITLE_LENGTH =
            "Title must be between 3 and 255 characters";
    private static final String ERROR_MESSAGE_DESCRIPTION_LENGTH =
            "Description must be less then 1000 characters";
    private static final String ERROR_MESSAGE_DUE_DATE_FUTURE =
            "Due date must be present or future date";
    private static final String ERROR_MESSAGE_TASK_PRIORITY =
            "Task priority must be provided";
    private static final String ERROR_MESSAGE_STATUS_PRIORITY =
            "Task status must be provided";
}
