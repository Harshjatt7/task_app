package com.learn.firstapp.mapper;

import com.learn.firstapp.domain.CreateTaskRequest;
import com.learn.firstapp.domain.dto.request.CreateTaskRequestDto;
import com.learn.firstapp.domain.dto.response.TaskResponseDto;
import com.learn.firstapp.domain.entity.Task;

public interface TaskMapper {

    CreateTaskRequest fromDto(CreateTaskRequestDto dto);

    TaskResponseDto toDto(Task task);

}
