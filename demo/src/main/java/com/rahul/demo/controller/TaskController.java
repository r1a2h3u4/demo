package com.rahul.demo.controller;

//import org.springframework.scheduling.config.Task;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    private List<Task> tasks = new ArrayList<>();

    // Add new task
    @PostMapping("/add")
    public String addTask(@RequestBody Task t) {
        tasks.add(t);
        return "Task added successfully: " + t.getTitle();
    }

    // View all tasks
    @GetMapping("/all")
    public List<Task> getAllTasks() {
        return tasks;
    }

    // Mark a task as completed
    @PutMapping("/complete/{id}")
    public String completeTask(@PathVariable int id) {
        for (Task t : tasks) {
            if (t.getId() == id) {
                t.setCompleted(true);
                return "Task marked as completed: " + t.getTitle();
            }
        }
        return "Task not found!";
    }

    // Delete a task
    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable int id) {
        Iterator<Task> iterator = tasks.iterator();
        while (iterator.hasNext()) {
            Task t = iterator.next();
            if (t.getId() == id) {
                iterator.remove();
                return "Task deleted successfully: " + t.getTitle();
            }
        }
        return "Task not found!";
    }
}
