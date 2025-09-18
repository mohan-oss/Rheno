package com.rheno.service;

import com.rheno.controller.dto.Task;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {
    List<Task> list = new ArrayList<>();

    public TaskService() {
        list.add(new Task("Brush", "8:30 am"));
        list.add(new Task("Fill excel", "10:00 am"));
    }

    public List<Task> getTasks() {
        return list;
    }

    public void addTask(Task task) {
        list.add(task);
    }
}
