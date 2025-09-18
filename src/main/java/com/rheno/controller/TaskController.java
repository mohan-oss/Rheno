package com.rheno.controller;

import com.rheno.controller.dto.Task;
import com.rheno.service.TaskService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
public class TaskController {

    private TaskService taskService;

    @GetMapping("")
    public ResponseEntity<List<Task>> getTasks() {
        log.info("getTasks called ");
        return ResponseEntity.ok(taskService.getTasks());
    }

    @PostMapping("")
    public ResponseEntity<Task> addTask(@RequestBody Task task) {
        taskService.addTask(task);
        log.info("addTask called {}", task);
        return ResponseEntity.ok(task);
    }
}
