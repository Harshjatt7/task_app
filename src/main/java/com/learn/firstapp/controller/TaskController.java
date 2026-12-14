package com.learn.firstapp.controller;

import com.learn.firstapp.domain.UpdateTaskRequest;
import com.learn.firstapp.domain.dto.request.CreateTaskRequestDto;
import com.learn.firstapp.domain.dto.request.UpdateTaskRequestDto;
import com.learn.firstapp.domain.dto.response.TaskResponseDto;
import com.learn.firstapp.mapper.TaskMapper;
import com.learn.firstapp.mapper.impl.TaskMapperImpl;
import com.learn.firstapp.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(path = "/api/v1/tasks")
public class TaskController {
    private final TaskService taskService;
    private final TaskMapper taskMapper;

    public TaskController(TaskService taskService, TaskMapperImpl taskMapper) {
        this.taskService = taskService;

        this.taskMapper = taskMapper;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody CreateTaskRequestDto request) {
        TaskResponseDto taskResponseDto = taskService.createTask(taskMapper.toCreateRequest(request));

        return ResponseEntity.status(HttpStatus.CREATED).body(taskResponseDto);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getAllTasks() {
        return ResponseEntity.ok(taskService.listTasks());
    }

    @PutMapping("/{taskId}")
    public ResponseEntity<TaskResponseDto> updateTask(
            @PathVariable UUID taskId,
            @Valid @RequestBody UpdateTaskRequestDto request
    ) {
        UpdateTaskRequest updateTaskRequest = taskMapper.toUpdateRequest(request);
        TaskResponseDto responseDto = taskService.updateTask(taskId, updateTaskRequest);
        return ResponseEntity.ok(responseDto);

    }

    @DeleteMapping("/{taskId}")
    public ResponseEntity<Void> deleteTask(@PathVariable UUID taskId) {
        taskService.deleteTask(taskId);
        return ResponseEntity.noContent().build();
    }


}
