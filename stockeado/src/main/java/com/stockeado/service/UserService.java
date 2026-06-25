package com.stockeado.service;

import com.stockeado.entity.User;
import com.stockeado.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User getUserById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public User saveUser(User user) {
        // In a real application, you should hash the password before saving
        return repository.save(user);
    }

    public User updateUser(Long id, User user) {
        User existingUser = repository.findById(id).orElse(null);
        if (existingUser != null) {
            existingUser.setUsername(user.getUsername());
            // You might not want to update the password this way
            // existingUser.setPassword(user.getPassword());
            existingUser.setRole(user.getRole());
            return repository.save(existingUser);
        }
        return null;
    }

    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
}