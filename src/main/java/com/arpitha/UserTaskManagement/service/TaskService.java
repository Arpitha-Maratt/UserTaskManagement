package com.arpitha.UserTaskManagement.service;


import com.arpitha.UserTaskManagement.dto.TaskDTO;
import com.arpitha.UserTaskManagement.entity.Task;
import com.arpitha.UserTaskManagement.exception.ResourceNotFoundException;
import com.arpitha.UserTaskManagement.repository.TaskRepository;
import com.arpitha.UserTaskManagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public void createTask(TaskDTO dto) {

        if (!userRepository.existsById(dto.getUserId())) {
            throw new ResourceNotFoundException(
                    "User not found with id " + dto.getUserId());
        }

        Task task = new Task();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setPriority(dto.getPriority());
        task.setScheduledTime(dto.getScheduledTime());
        task.setUserId(dto.getUserId());

        taskRepository.save(task);
    }

    public Task getTask(Integer id) {

        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Task not found with id " + id);
        }

        return taskRepository.findById(id);
    }

    public List<Task> getAllTasks() {

        return taskRepository.findAll();
    }

    public void updateTask(Integer id, TaskDTO dto) {

        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Task not found with id " + id);
        }

        Task task = new Task();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setPriority(dto.getPriority());
        task.setScheduledTime(dto.getScheduledTime());
        task.setUserId(dto.getUserId());

        taskRepository.update(id, task);
    }

    public void deleteTask(Integer id) {

        if (!taskRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Task not found with id " + id);
        }

        taskRepository.delete(id);
    }
}