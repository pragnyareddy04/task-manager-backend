package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:3000") // Allow React frontend access
public class TaskController {

    @Autowired
    private TaskRepository taskRepo;

    // ✅ PRIORITY SORTING ALGORITHM (High > Medium > Low)
    private int getPriorityValue(String priority) {
        return switch (priority.toUpperCase()) {
            case "HIGH" -> 1;
            case "MEDIUM" -> 2;
            case "LOW" -> 3;
            default -> 4;
        };
    }

    @GetMapping
    public List<Task> getAllTasks() {
    	
        List<Task> tasks = taskRepo.findAll();
        tasks.sort(Comparator.comparingInt(task -> getPriorityValue(task.getPriority())));
        return tasks;
        
    }

    @GetMapping("/")
    public String welcome() {
        return "Welcome to Task Manager Backend API!";
    }

    @PostMapping
    public Task createTask(@RequestBody Task task) {
        return taskRepo.save(task);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        task.setId(id);
        return taskRepo.save(task);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskRepo.deleteById(id);
    }
}
