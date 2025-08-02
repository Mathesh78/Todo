package com.example.Todo.controller;

import com.example.Todo.Task;
import com.example.Todo.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//@RequestParam deals with query parameters, while @PathVariable extracts values from URI templates in the URL path.

@Controller
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping("/tasks")
    public String getTasks(Model model){
        List<Task> tasks = taskService.getTasks();
        model.addAttribute("tasks",tasks);
        return "tasks";
    }

    @PostMapping
    public String createTasks(@RequestParam String title)  { //Redirects to "redirect:/tasks", which refreshes the task list after adding a new task.

        taskService.createTasks(title);
        return "redirect:/tasks"; //The tasks list is refreshed .It will redirect to rootURL of the application
    }

    @GetMapping("/{id}/delete")
    public String deleteTask(@PathVariable int id){
        taskService.deleteTask(id);
        return "redirect:/tasks";

        //Clicking a "Delete" button for Task #2 sends a request to /2/delete → Task #2 is removed → Redirects to /tasks.
    }

    @GetMapping("/{id}/toggle")
    public String toggleTask(@PathVariable int id){
        taskService.toggleTask(id);
        return "redirect:/tasks";

        //Clicking "Mark as Done" for Task #2 → Calls /2/toggle → Task #2 is marked Completed → Redirects to /tasks.

    }
}