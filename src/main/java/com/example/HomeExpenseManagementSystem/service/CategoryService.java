package com.example.HomeExpenseManagementSystem.service;

import com.example.HomeExpenseManagementSystem.entites.Category;
import com.example.HomeExpenseManagementSystem.entites.User;
import com.example.HomeExpenseManagementSystem.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class CategoryService {
    @Autowired
    CategoryRepository categoryRepository;
    public Category addCategory(Category category) {

        if (category.getName()== null || category.getName().isBlank()) {
            throw new RuntimeException("Name cannot be null or empty");
        }

        boolean exists = categoryRepository.getCategoryByName(category.getName()).isPresent();
        if (exists) {
            throw new RuntimeException("Name already exists: " + category.getName());
        }

        return categoryRepository.save(category);
    }

    public Category updateCategory(Category category) {
        return categoryRepository.findById(category.getId())
                .map(existingUser -> {
                    existingUser.setName(category.getName());

                    return categoryRepository.save(existingUser);
                })
                .orElseThrow(() -> new RuntimeException("Category not found with email: " + category.getName()));
    }

    public Optional<Category> getByName(String name){
        Optional<Category> userByName = categoryRepository.getCategoryByName(name);
        if (!userByName.isPresent())
            throw new RuntimeException("Category Not Found with name: "+name);

        return userByName;
    }
    public void deleteCategory(String name) {

        Category existingCategory = categoryRepository.getCategoryByName(name)
                .orElseThrow(() ->
                        new RuntimeException("Category not found with name: " + name)
                );

        categoryRepository.delete(existingCategory);
    }
}
