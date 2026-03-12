package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    List<Task> tasks = new ArrayList<>();

    @PostMapping
    public String addTask(@RequestBody Task task) {
        tasks.add(task);
        return "Task Added";
    }

    @GetMapping
    public List<Task> getTasks() {
        return tasks;
    }
}