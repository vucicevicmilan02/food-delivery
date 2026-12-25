package com.fooddelivery.backend.service;

import com.fooddelivery.backend.dto.CategoryResponse;
import com.fooddelivery.backend.dto.MenuCategoryResponse;
import com.fooddelivery.backend.dto.MenuItemResponse;
import com.fooddelivery.backend.dto.MenuResponse;
import com.fooddelivery.backend.entity.Restaurant;
import com.fooddelivery.backend.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class MenuService {

    private final RestaurantService restaurantService;

    private final CategoryService categoryService;

    private final MenuItemRepository menuItemRepository;

    public MenuService(RestaurantService restaurantService,
                       CategoryService categoryService,
                       MenuItemRepository menuItemRepository){
        this.restaurantService = restaurantService;
        this.categoryService = categoryService;
        this.menuItemRepository = menuItemRepository;
    }

    public MenuResponse getMenu(UUID restaurantId){
        Restaurant restaurant = restaurantService.findEntity(restaurantId);

        List<CategoryResponse> categories = categoryService.getByRestaurant(restaurantId);

        List<MenuItemResponse> allItems = menuItemRepository
                .findByCategoryRestaurantIdOrderByName(restaurantId)
                .stream()
                .map(item -> MenuItemResponse.from(item))
                .toList();

        List<MenuCategoryResponse> menuCategories = new ArrayList<>();
        for (CategoryResponse cat : categories) {
            List<MenuItemResponse> items = allItems.stream()
                    .filter(item -> item.categoryId().equals(cat.id()))
                    .toList();
            menuCategories.add(new MenuCategoryResponse(cat.id(), cat.name(), cat.displayOrder(), items));
        }

        return new MenuResponse(restaurantId, restaurant.getName(), menuCategories);
    }
}
