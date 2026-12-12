package com.learn.firstapp.controller;

import com.learn.firstapp.domain.dto.request.CreateTaskRequestDto;
import com.learn.firstapp.domain.dto.response.TaskResponseDto;
import com.learn.firstapp.domain.entity.Task;
import com.learn.firstapp.mapper.impl.TaskMapperImpl;
import com.learn.firstapp.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/v1/task")
public class TaskController {
    private final TaskService taskService;
    private final TaskMapperImpl taskMapper;

    public TaskController(TaskService taskService, TaskMapperImpl taskMapper) {
        this.taskService = taskService;

        this.taskMapper = taskMapper;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody CreateTaskRequestDto request) {
        Task task = taskService.createTask(taskMapper.fromDto(request));
        TaskResponseDto taskResponseDto = taskMapper.toDto(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(taskResponseDto);
    }


}
