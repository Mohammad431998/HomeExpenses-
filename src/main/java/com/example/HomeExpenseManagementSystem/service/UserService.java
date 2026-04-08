package com.example.HomeExpenseManagementSystem.service;

import com.example.HomeExpenseManagementSystem.entites.User;
import com.example.HomeExpenseManagementSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;
    public User addUser(User user) {

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new RuntimeException("Email cannot be null or empty");
        }

        boolean exists = userRepository.getUserByEmail(user.getEmail()).isPresent();
        if (exists) {
            throw new RuntimeException("Email already exists: " + user.getEmail());
        }

        return userRepository.save(user);
    }

    public User updateUser(User user) {
        return userRepository.getUserByEmail(user.getEmail())
                .map(existingUser -> {
                    existingUser.setUsername(user.getUsername());

                    return userRepository.save(existingUser);
                })
                .orElseThrow(() -> new RuntimeException("User not found with email: " + user.getEmail()));
    }

    public Optional<User> getByEmail(String email){
        Optional<User> userByEmail = userRepository.getUserByEmail(email);
        if (!userByEmail.isPresent())
         throw new RuntimeException("User Not Found with email: "+email);

        return userByEmail;
    }
    public void deleteUser(String email) {

        User existingUser = userRepository.getUserByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found with email: " + email)
                );

        userRepository.delete(existingUser);
    }
}


