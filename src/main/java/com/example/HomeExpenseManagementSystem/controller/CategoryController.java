package com.example.HomeExpenseManagementSystem.controller;

import com.example.HomeExpenseManagementSystem.entites.Category;
import com.example.HomeExpenseManagementSystem.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/category")
@RequiredArgsConstructor
public class CategoryController {
    @Autowired
    private final CategoryService categoryService;

    @PostMapping("/addCategory")
    public ResponseEntity<?> addCategory(@Valid @RequestBody Category category) {
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(categoryService.addCategory(category));
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }

    @PutMapping("/updateCategory")
    public ResponseEntity<?> updateCategory(@Valid @RequestBody Category category) {
        try {
            return ResponseEntity.ok(categoryService.updateCategory(category));
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage());
        }
    }

    @GetMapping("/{name}")
    public ResponseEntity<Category> getByName(@PathVariable String name) {
        Category category = categoryService.getByName(name)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return ResponseEntity.ok(category);
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<Void> deleteCategory(@PathVariable String name) {
        categoryService.deleteCategory(name);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
