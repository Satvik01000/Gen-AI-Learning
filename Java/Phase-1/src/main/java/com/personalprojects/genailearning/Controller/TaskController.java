package com.personalprojects.genailearning.Controller;

import com.personalprojects.genailearning.Entity.TaskModel;
import com.personalprojects.genailearning.Service.CreateTask;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final CreateTask createTask;

    public TaskController(CreateTask createTask) {
        this.createTask = createTask;
    }

    @PostMapping
    public ResponseEntity<TaskModel> addTask(@RequestBody TaskModel request) {
        TaskModel saved = createTask.addTask(
                request.getTitle(),
                request.getDescription(),
                request.getStatus()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
