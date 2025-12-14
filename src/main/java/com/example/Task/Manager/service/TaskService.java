package com.example.Task.Manager.service;

import com.example.Task.Manager.dto.TaskInputDto;
import com.example.Task.Manager.dto.TaskOutputDto;
import com.example.Task.Manager.entity.Task;
import com.example.Task.Manager.repository.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class TaskService
{
    @Autowired
    private TaskRepo taskRepo;
    public String addTask(TaskInputDto taskInputDto)
    { Task task = new Task();
        task.setTitle(taskInputDto.getTitle());
        task.setDescription(taskInputDto.getDescription());
        taskRepo.save(task);
       return "Task added!! ";
    }
    public TaskOutputDto getTask(long id)
    { Task task = taskRepo.findById(id).orElse(null);
        TaskOutputDto taskOutputDto = new TaskOutputDto();
        taskOutputDto.setId(task.getId());
        taskOutputDto.setTitle(task.getTitle());
        taskOutputDto.setDescription(task.getDescription());
        taskOutputDto.setCompleted(task.isCompleted());
        return taskOutputDto;
    }
    public String updateTask(long id, TaskInputDto taskInputDto)
    {
        Task task = taskRepo.findById(id).orElse(null);
        if (task != null) {
            taskInputDto.setTitle(taskInputDto.getTitle());
            taskInputDto.setDescription(taskInputDto.getDescription());
            taskInputDto.setCompleted(taskInputDto.isCompleted());
            task.setId(id);
            taskRepo.save(task);
            return "Task Updated Successfully!!";
        }
        return "Task not founded!!";
    }
    public String removeTask(long id)
    {  String name = taskRepo.findById(id).orElse(null).getTitle().toUpperCase();
        taskRepo.deleteById(id);
        return "Task Removed Successfully!!";
    }
     }

