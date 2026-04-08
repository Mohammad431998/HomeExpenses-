package com.example.HomeExpenseManagementSystem.service;

import com.example.HomeExpenseManagementSystem.entites.Category;
import com.example.HomeExpenseManagementSystem.entites.Transaction;
import com.example.HomeExpenseManagementSystem.entites.User;
import com.example.HomeExpenseManagementSystem.repository.CategoryRepository;
import com.example.HomeExpenseManagementSystem.repository.TransactionRepository;
import com.example.HomeExpenseManagementSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ExpenseService {
    @Autowired
    private TransactionRepository transactionRepo;
    @Autowired private CategoryRepository categoryRepo;
    @Autowired private UserRepository userRepo;

    public Transaction addTransaction(Long userId, Long categoryId, Transaction transaction) {
        User user = userRepo.findById(userId).orElseThrow();
        Category category = categoryRepo.findById(categoryId).orElseThrow();

        transaction.setUser(user);
        transaction.setCategory(category);
        transaction.setDate(LocalDateTime.now());

        return transactionRepo.save(transaction);
    }
}

