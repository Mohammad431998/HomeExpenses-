package com.example.HomeExpenseManagementSystem.entites;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double amount;
    private String description;
    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    private TransactionType type; // INCOME or EXPENSE

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category; // المعاملة تتبع فئة معينة

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // المعاملة تتبع مستخدم معين
}
