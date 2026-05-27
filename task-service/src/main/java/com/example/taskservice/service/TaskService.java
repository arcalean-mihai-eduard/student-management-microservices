package com.example.taskservice.service;

import com.example.taskservice.model.Task;
import com.example.taskservice.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserServiceClient userServiceClient;

    public TaskService(TaskRepository taskRepository, UserServiceClient userServiceClient) {
        this.taskRepository = taskRepository;
        this.userServiceClient = userServiceClient;
    }

    public Task createTask(Task task) {
        boolean exists = userServiceClient.userExists(task.getUserId());

        if (!exists) {
            throw new IllegalArgumentException("User with ID " + task.getUserId() + " does not exist.");
        }

        return taskRepository.save(task);
    }

    public List<Task> getTasksByUserId(Long userId) {
        boolean exists = userServiceClient.userExists(userId);

        if (!exists) {
            throw new IllegalArgumentException("User with ID " + userId + " does not exist.");
        }

        return taskRepository.findByUserId(userId);
    }
}
