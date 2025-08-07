package com.project.todo_app.service;

import com.project.todo_app.models.Task;
import com.project.todo_app.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    TaskRepository taskRepository;

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    public void createTask(String title) {
        Task task =new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepository.save(task);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
    public void toggleTask(Long id) {
        Task task=taskRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Invalid id "));
        task.setCompleted(!task.isCompleted());
        taskRepository.save(task);
    }
}
