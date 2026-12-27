package com.personalprojects.genailearning.Service;

import com.personalprojects.genailearning.Entity.TaskModel;
import com.personalprojects.genailearning.Repository.TaskRepo;
import org.springframework.stereotype.Service;

@Service
public class CreateTask {
    private final TaskRepo taskRepo;

    public CreateTask(TaskRepo taskRepo) {
        this.taskRepo = taskRepo;
    }

    public TaskModel addTask(String title, String description, Boolean status) {
        TaskModel task = new TaskModel();
        task.setTitle(title);
        task.setDescription(description);
        task.setStatus(status != null ? status : false);

        return taskRepo.save(task);
    }
}
