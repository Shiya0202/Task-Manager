package com.example.Task.Manager.controller;

import com.example.Task.Manager.dto.TaskInputDto;
import com.example.Task.Manager.dto.TaskOutputDto;
import com.example.Task.Manager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class TaskController
{
    @Autowired
    private TaskService taskService;
    public String addTask(TaskInputDto taskInputDto){
        return taskService.addTask(taskInputDto);}
    @GetMapping("/getTask/(id)")
    public TaskOutputDto gettask(@PathVariable Long id){
        return taskService.getTask(id);
    }
    @PutMapping("/updatetask")
    public String updatetask(@RequestParam Long id, @RequestBody TaskInputDto taskInputDto) {
        return taskService.updateTask(id, taskInputDto);
    }
    @DeleteMapping("/removetask")
    public String removetask(@RequestParam Long id) {
        return taskService.removeTask(id);
    }
}
