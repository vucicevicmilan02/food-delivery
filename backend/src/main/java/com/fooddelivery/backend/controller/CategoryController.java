package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.dto.CategoryRequest;
import com.fooddelivery.backend.dto.CategoryResponse;
import com.fooddelivery.backend.entity.Category;
import com.fooddelivery.backend.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService){
        this.categoryService = categoryService;
    }

    @PostMapping("/restaurants/{id}/categories")
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse create(@PathVariable UUID id, @Valid @RequestBody CategoryRequest request){
        return categoryService.create(id, request);
    }


    @PutMapping("/categories/{id}")
    public CategoryResponse update(@PathVariable UUID id, @Valid @RequestBody CategoryRequest request){
        return categoryService.update(id, request);
    }

    @DeleteMapping("/categories/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id){
        categoryService.delete(id);
    }

}
