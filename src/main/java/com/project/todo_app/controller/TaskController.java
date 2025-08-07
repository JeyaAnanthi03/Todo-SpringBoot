package com.project.todo_app.controller;

import com.project.todo_app.models.Task;
import com.project.todo_app.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {
  @Autowired
  TaskService taskService;

    @GetMapping
    public List<Task> getTasks() {
        return taskService.getAllTasks();
    }


    @PostMapping
    public String createTask(@RequestParam String title) {
        taskService.createTask(title);
        return "Task Added Successfully";
    }


    @DeleteMapping("/{id}")
    public String deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return "Task deleted successfully";
    }


    @PutMapping("/{id}/toggle")
    public String toggleTask(@PathVariable Long id) {
        taskService.toggleTask(id);
        return "Toggle Task Successful";
    }
}
