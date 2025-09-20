package com.task.demo.repository;

import com.task.demo.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    Task findBytitle(String title);
    List<Task> getAllByStatus(String status);

}
