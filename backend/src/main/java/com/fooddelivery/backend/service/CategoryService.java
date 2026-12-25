package com.fooddelivery.backend.service;

import com.fooddelivery.backend.dto.CategoryRequest;
import com.fooddelivery.backend.dto.CategoryResponse;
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

    public List<CategoryResponse> getByRestaurant(UUID restaurantId){
        return categoryRepository.findByRestaurantIdOrderByDisplayOrder(restaurantId)
                .stream()
                .map(cat -> CategoryResponse.from(cat))
                .toList();
    }

    public CategoryResponse create(UUID restaurantId, CategoryRequest request){
        Restaurant restaurant = restaurantService.findEntity(restaurantId);

        Category category = new Category();
        category.setRestaurant(restaurant);
        category.setName(request.name());
        category.setDisplayOrder(request.displayOrder());
        return CategoryResponse.from(categoryRepository.save(category));
    }

    public CategoryResponse update(UUID id, CategoryRequest request){
        Category existing = findEntity(id);
        existing.setName(request.name());
        existing.setDisplayOrder(request.displayOrder());
        return CategoryResponse.from(categoryRepository.save(existing));
    }

    public void delete(UUID id){
        Category existing = findEntity(id);
        categoryRepository.delete(existing);
    }

    Category findEntity(UUID id){
        return categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Kategorija nije pronadjena: " + id));
    }
}
