package com.example.Todo.service;

import com.example.Todo.Task;
import com.example.Todo.repo.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepo taskRepo;

    public List<Task> getTasks() {
        return taskRepo.findAll();
    }

    public void createTasks(String title){
        Task task = new Task();
        task.setTitle(title);
        task.setCompleted(false);
        taskRepo.save(task);
    }

    public void deleteTask(int id) {
        taskRepo.deleteById(id);
    }

    public void toggleTask(int id) {
        Task task = taskRepo.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid Task id"));
        task.setCompleted(!task.isCompleted());
        taskRepo.save(task);
    }
}