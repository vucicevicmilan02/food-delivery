package com.fooddelivery.backend.service;

import com.fooddelivery.backend.dto.CategoryResponse;
import com.fooddelivery.backend.dto.MenuCategoryResponse;
import com.fooddelivery.backend.dto.MenuItemResponse;
import com.fooddelivery.backend.dto.MenuResponse;
import com.fooddelivery.backend.entity.Category;
import com.fooddelivery.backend.entity.Restaurant;
import com.fooddelivery.backend.repository.CategoryRepository;
import com.fooddelivery.backend.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class MenuService {

    private final RestaurantService restaurantService;

    private final CategoryRepository categoryRepository;

    private final MenuItemRepository menuItemRepository;

    public MenuService(RestaurantService restaurantService,
                       CategoryRepository categoryRepository,
                       MenuItemRepository menuItemRepository){
        this.restaurantService = restaurantService;
        this.categoryRepository = categoryRepository;
        this.menuItemRepository = menuItemRepository;
    }

    public MenuResponse getMenu(UUID restaurantId){
        List<Category> categories = categoryRepository.findWithRestaurant(restaurantId);

        if (categories.isEmpty()) {
            Restaurant restaurant = restaurantService.findEntity(restaurantId);
            return new MenuResponse(restaurantId, restaurant.getName(), List.of());
        }

        Restaurant restaurant = categories.get(0).getRestaurant();

        List<MenuItemResponse> allItems = menuItemRepository
                .findByCategoryRestaurantIdOrderByName(restaurantId)
                .stream()
                .map(item -> MenuItemResponse.from(item))
                .toList();

        List<MenuCategoryResponse> menuCategories = new ArrayList<>();
        for (Category cat : categories) {
            List<MenuItemResponse> items = allItems.stream()
                    .filter(item -> item.categoryId().equals(cat.getId()))
                    .toList();
            menuCategories.add(new MenuCategoryResponse(cat.getId(), cat.getName(), cat.getDisplayOrder(), items));
        }

        return new MenuResponse(restaurantId, restaurant.getName(), menuCategories);
    }
}
