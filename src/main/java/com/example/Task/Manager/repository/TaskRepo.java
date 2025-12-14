package com.example.Task.Manager.repository;

import com.example.Task.Manager.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepo extends JpaRepository<Task, Long> {
    List<Task> findByCompleted(boolean completed);
}