package com.learn.firstapp.mapper.impl;

import com.learn.firstapp.domain.CreateTaskRequest;
import com.learn.firstapp.domain.UpdateTaskRequest;
import com.learn.firstapp.domain.dto.request.CreateTaskRequestDto;
import com.learn.firstapp.domain.dto.request.UpdateTaskRequestDto;
import com.learn.firstapp.domain.dto.response.TaskResponseDto;
import com.learn.firstapp.domain.entity.Task;
import com.learn.firstapp.mapper.TaskMapper;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class TaskMapperImpl implements TaskMapper {

    @Override
    public CreateTaskRequest toCreateRequest(CreateTaskRequestDto dto) {
        return new CreateTaskRequest(
                dto.title(),
                dto.description(),
                dto.dueDate(),
                dto.priority()
        );
    }

    @Override
    public UpdateTaskRequest toUpdateRequest(UpdateTaskRequestDto dto) {
        return new UpdateTaskRequest(
                dto.title(),
                dto.description(),
                dto.dueDate(),
                dto.priority(),
                dto.status()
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

    @Override
    public void updateTask(UpdateTaskRequest request, Task task) {
        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setDueDate(request.dueDate());
        task.setPriority(request.priority());
        task.setStatus(request.status());
        task.setUpdated(Instant.now());

    }
}
