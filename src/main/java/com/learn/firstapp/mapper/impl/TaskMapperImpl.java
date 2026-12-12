package com.learn.firstapp.mapper.impl;

import com.learn.firstapp.domain.CreateTaskRequest;
import com.learn.firstapp.domain.dto.request.CreateTaskRequestDto;
import com.learn.firstapp.domain.dto.response.TaskResponseDto;
import com.learn.firstapp.domain.entity.Task;
import com.learn.firstapp.mapper.TaskMapper;
import org.springframework.stereotype.Component;

@Component
public class TaskMapperImpl implements TaskMapper {

    @Override
    public CreateTaskRequest fromDto(CreateTaskRequestDto dto) {
        return new CreateTaskRequest(
                dto.title(),
                dto.description(),
                dto.dueDate(),
                dto.priority()
        );
    }

    @Override
    public TaskResponseDto toDto(Task task) {
        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getPriority(),
                task.getStatus(),
                task.getCreated(),
                task.getUpdated()
        );
    }
}
