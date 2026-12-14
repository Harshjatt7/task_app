package com.learn.firstapp.service;

import com.learn.firstapp.domain.CreateTaskRequest;
import com.learn.firstapp.domain.UpdateTaskRequest;
import com.learn.firstapp.domain.dto.response.TaskResponseDto;

import java.util.List;
import java.util.UUID;

public interface TaskService {

    TaskResponseDto createTask(CreateTaskRequest request);

    List<TaskResponseDto> listTasks();

    TaskResponseDto updateTask(UUID id, UpdateTaskRequest request);

    void deleteTask(UUID id);
}
