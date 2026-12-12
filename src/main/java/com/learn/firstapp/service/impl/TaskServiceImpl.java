package com.learn.firstapp.service.impl;

import com.learn.firstapp.domain.CreateTaskRequest;
import com.learn.firstapp.domain.entity.Task;
import com.learn.firstapp.domain.entity.TaskStatus;
import com.learn.firstapp.repository.TaskRepo;
import com.learn.firstapp.service.TaskService;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepo taskRepo;

    public TaskServiceImpl(TaskRepo taskRepo) {
        this.taskRepo = taskRepo;
    }

    @Override
    public Task createTask(CreateTaskRequest request) {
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
        return taskRepo.save(task);
    }
}
