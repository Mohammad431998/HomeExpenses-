package com.example.HomeExpenseManagementSystem.entites;

import jakarta.persistence.*;

import lombok.Data;
import lombok.NonNull;

@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String email;
}
