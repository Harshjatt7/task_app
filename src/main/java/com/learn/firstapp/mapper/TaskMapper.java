package com.learn.firstapp.mapper;

import com.learn.firstapp.domain.CreateTaskRequest;
import com.learn.firstapp.domain.UpdateTaskRequest;
import com.learn.firstapp.domain.dto.request.CreateTaskRequestDto;
import com.learn.firstapp.domain.dto.request.UpdateTaskRequestDto;
import com.learn.firstapp.domain.dto.response.TaskResponseDto;
import com.learn.firstapp.domain.entity.Task;

public interface TaskMapper {

    CreateTaskRequest toCreateRequest(CreateTaskRequestDto dto);

    UpdateTaskRequest toUpdateRequest(UpdateTaskRequestDto dto);

    TaskResponseDto toDto(Task task);

    void updateTask(UpdateTaskRequest request, Task task);

}
