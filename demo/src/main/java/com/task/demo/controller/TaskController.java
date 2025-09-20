package com.task.demo.controller;

import com.task.demo.dto.TaskRequest;
import com.task.demo.model.Task;
import com.task.demo.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<List<Task>> AllTasks() {
        List<Task> taskListResponse = taskService.getAll();

        return ResponseEntity.ok(taskListResponse);
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody TaskRequest taskRequest) {
        Task taskSaved = taskService.save(taskRequest);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(taskSaved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        Task taskResponse = taskService.getById(id);

        return ResponseEntity.ok(taskResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody TaskRequest taskRequest) {
        Task taskResponse = taskService.updateTask(id, taskRequest);
        return ResponseEntity.ok(taskResponse);
    }

    @DeleteMapping
    public ResponseEntity<String> deleteTask(@RequestBody Task task) {
        taskService.deleteTask(task);

        return ResponseEntity.ok("deleted...");
    }
}
