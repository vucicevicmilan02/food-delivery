package com.fooddelivery.backend.service;

import com.fooddelivery.backend.entity.Category;
import com.fooddelivery.backend.entity.Restaurant;
import com.fooddelivery.backend.exception.NotFoundException;
import com.fooddelivery.backend.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    private final RestaurantService restaurantService;

    public CategoryService(CategoryRepository categoryRepository,
                           RestaurantService restaurantService){
        this.categoryRepository = categoryRepository;
        this.restaurantService = restaurantService;
    }

    public List<Category> getByRestaurant(UUID restaurantId){
         return categoryRepository.findByRestaurantIdOrderByDisplayOrder(restaurantId);
    }

    public Category create(UUID restaurantId, Category category){
        Restaurant restaurant = restaurantService.getById(restaurantId);
        category.setRestaurant(restaurant);
        return categoryRepository.save(category);
    }

    public Category getById(UUID id){
        return categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Kategorija nije pronadjena:" + id));
    }

    public Category update(UUID id, Category category){
        Category existing = getById(id);
        existing.setName(category.getName());
        existing.setDisplayOrder(category.getDisplayOrder());
        return categoryRepository.save(existing);
    }

    public void delete(UUID id){
        Category existing = getById(id);
        categoryRepository.delete(existing);
    }
}
