package com.arpitha.UserTaskManagement.controller;

import com.arpitha.UserTaskManagement.dto.TaskDTO;
import com.arpitha.UserTaskManagement.entity.Task;
import com.arpitha.UserTaskManagement.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping
    public ResponseEntity<String> createTask(
            @Valid @RequestBody TaskDTO dto) {

        service.createTask(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("Task Created Successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTask(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                service.getTask(id));
    }

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {

        return ResponseEntity.ok(
                service.getAllTasks());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateTask(
            @PathVariable Integer id,
            @Valid @RequestBody TaskDTO dto) {

        service.updateTask(id, dto);

        return ResponseEntity.ok(
                "Task Updated Successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(
            @PathVariable Integer id) {

        service.deleteTask(id);

        return ResponseEntity.ok(
                "Task Deleted Successfully");
    }
}
