package com.learn.firstapp.service;

import com.learn.firstapp.domain.CreateTaskRequest;
import com.learn.firstapp.domain.entity.Task;

public interface TaskService {

    Task createTask(CreateTaskRequest request);
}
