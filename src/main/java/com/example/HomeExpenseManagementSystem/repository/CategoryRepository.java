package com.example.HomeExpenseManagementSystem.repository;

import com.example.HomeExpenseManagementSystem.entites.Category;
import com.example.HomeExpenseManagementSystem.entites.Transaction;
import com.example.HomeExpenseManagementSystem.entites.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    Optional<Category> getCategoryByName(String name);

}