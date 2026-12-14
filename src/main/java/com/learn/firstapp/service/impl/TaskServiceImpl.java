package com.learn.firstapp.service.impl;

import com.learn.firstapp.domain.CreateTaskRequest;
import com.learn.firstapp.domain.UpdateTaskRequest;
import com.learn.firstapp.domain.dto.response.TaskResponseDto;
import com.learn.firstapp.domain.entity.Task;
import com.learn.firstapp.domain.entity.TaskStatus;
import com.learn.firstapp.mapper.TaskMapper;
import com.learn.firstapp.repository.TaskRepo;
import com.learn.firstapp.service.TaskService;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepo taskRepo;
    private final TaskMapper taskMapper;

    public TaskServiceImpl(TaskRepo taskRepo, TaskMapper taskMapper) {
        this.taskRepo = taskRepo;
        this.taskMapper = taskMapper;
    }

    @Override
    public TaskResponseDto createTask(CreateTaskRequest request) {
        Instant now = Instant.now();
        Task task = new Task(
                null,
                request.title(),
                request.description(),
                request.dueDate(),
                TaskStatus.OPEN,
                request.priority(),
                now,
                now
        );
        taskRepo.save(task);

        return taskMapper.toDto(task);

    }

    @Override
    public List<TaskResponseDto> listTasks() {
        return taskRepo.findAll()
                .stream()
                .map(task -> new TaskResponseDto(task.getId(), task.getTitle(), task.getDescription(), task.getDueDate(), task.getPriority(), task.getStatus(), task.getCreated(), task.getUpdated())).toList();

    }

    @Override
    public TaskResponseDto updateTask(UUID id, UpdateTaskRequest request) {
        Task task = taskRepo.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        taskMapper.updateTask(request, task);
        Task updatedTask = taskRepo.save(task);

        return taskMapper.toDto(updatedTask);
    }

    @Override
    public void deleteTask(UUID id) {
        Task task = taskRepo.findById(id).orElseThrow(() -> new RuntimeException("Task not found"));
        taskRepo.delete(task);
        

    }
}
