package com.danish.tasktracker;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final List<Task> tasks = new ArrayList<>();
    private long nextId = 1;

    @GetMapping
    public List<Task> getTasks() {
        return tasks;
    }

    @PostMapping
    public Task createTask(@RequestBody TaskRequest request) {
        Task task = new Task(nextId++, request.title(), false);
        tasks.add(task);
        return task;
    }

    public record TaskRequest(String title) {
    }
}
