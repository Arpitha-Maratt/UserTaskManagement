package com.arpitha.UserTaskManagement.service;

import com.arpitha.UserTaskManagement.dto.UserDTO;
import com.arpitha.UserTaskManagement.entity.User;
import com.arpitha.UserTaskManagement.exception.ResourceNotFoundException;
import com.arpitha.UserTaskManagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public void createUser(UserDTO dto) {

        User user = new User();

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());

        repository.save(user);
    }

    public User getUser(Integer id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "User not found with id " + id);
        }

        return repository.findById(id);
    }

    public List<User> getAllUsers() {

        return repository.findAll();
    }

    public void updateUser(Integer id, UserDTO dto) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "User not found with id " + id);
        }

        User user = new User();

        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());

        repository.update(id, user);
    }

    public void deleteUser(Integer id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "User not found with id " + id);
        }

        repository.delete(id);
    }
}