package com.task.demo.service.impl;

import com.task.demo.dto.TaskRequest;
import com.task.demo.exception.ResourceNotFoundException;
import com.task.demo.model.Task;
import com.task.demo.repository.TaskRepository;
import com.task.demo.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    @Override
    public List<Task> getAll() {
        return taskRepository.findAll();
    }

    @Override
    public Task save(TaskRequest taskRequest) {
        Task task = mapper(taskRequest);
        return taskRepository.save(task);
    }

    @Override
    public Task getById(Long id) {
        Optional<Task> task = taskRepository.findById(id);

        if (task.isEmpty()) throw new ResourceNotFoundException("The Task not found. id: %s", id.toString());

        return task.get();
    }

    @Override
    public Task updateTask(Long id, TaskRequest taskRequest) {
        Task task = this.getById(id);

        task.setTitle(taskRequest.getTitle());
        task.setDescription(taskRequest.getDescription());
        task.setStatus(taskRequest.getStatus());

        return taskRepository.save(task);
    }

    @Override
    public void deleteTask(Task task) {
        taskRepository.delete(task);
    }

    public static Task mapper(TaskRequest taskRequest) {
        return new Task(taskRequest.getId(), taskRequest.getTitle(), taskRequest.getDescription(), taskRequest.getStatus());
    }

}
