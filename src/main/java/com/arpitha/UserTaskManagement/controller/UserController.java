package com.arpitha.UserTaskManagement.controller;

import com.arpitha.UserTaskManagement.dto.UserDTO;
import com.arpitha.UserTaskManagement.entity.User;
import com.arpitha.UserTaskManagement.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @PostMapping
    public ResponseEntity<String> createUser(
            @Valid @RequestBody UserDTO dto) {

        service.createUser(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User Created Successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                service.getUser(id));
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {

        return ResponseEntity.ok(
                service.getAllUsers());
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(
            @PathVariable Integer id,
            @Valid @RequestBody UserDTO dto) {

        service.updateUser(id, dto);

        return ResponseEntity.ok(
                "User Updated Successfully");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(
            @PathVariable Integer id) {

        service.deleteUser(id);

        return ResponseEntity.ok(
                "User Deleted Successfully");
    }
}