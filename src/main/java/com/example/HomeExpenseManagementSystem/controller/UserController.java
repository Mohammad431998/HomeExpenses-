package com.example.HomeExpenseManagementSystem.controller;

import com.example.HomeExpenseManagementSystem.entites.User;
import com.example.HomeExpenseManagementSystem.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    @Autowired
    private final UserService userService;
    @PostMapping("/addUser")
    public ResponseEntity<?> addUser(@Valid @RequestBody User user) {
       try {
           return ResponseEntity
                   .status(HttpStatus.CREATED)
                   .body(userService.addUser(user));
       }catch (RuntimeException ex) {
           return ResponseEntity.status(HttpStatus.NOT_FOUND)
                   .body(ex.getMessage());
       }
    }
    @PutMapping("/updateUser")
    public ResponseEntity<?> updateUser(@Valid @RequestBody User user) {
        try {
            return ResponseEntity.ok(userService.updateUser(user));
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }
    @GetMapping("/{email}")
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        User user = userService.getByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return ResponseEntity.ok(user);
    }
    @DeleteMapping("/{email}")
    public ResponseEntity<Void> deleteUser(@PathVariable String email) {
        userService.deleteUser(email);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
