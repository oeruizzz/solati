package com.task.demo.service;

import com.task.demo.dto.TaskRequest;
import com.task.demo.model.Task;

import java.util.List;

public interface TaskService {
    List<Task> getAll();
    Task save(TaskRequest task);
    Task getById(Long id);
    Task updateTask(Long id, TaskRequest task);
    void deleteTask(Task task);
}
