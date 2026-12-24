package com.fooddelivery.backend.service;

import com.fooddelivery.backend.dto.MenuItemResponse;
import com.fooddelivery.backend.entity.Category;
import com.fooddelivery.backend.entity.MenuItem;
import com.fooddelivery.backend.exception.NotFoundException;
import com.fooddelivery.backend.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class MenuItemService {

    private final CategoryService categoryService;

    private final MenuItemRepository menuItemRepository;

    public MenuItemService(MenuItemRepository menuItemRepository,
                           CategoryService categoryService){
        this.menuItemRepository = menuItemRepository;
        this.categoryService = categoryService;
    }


    public MenuItemResponse create(UUID categoryId, MenuItem menuItem){
        Category category = categoryService.getById(categoryId);
        menuItem.setCategory(category);
        return MenuItemResponse.from(menuItemRepository.save(menuItem));
    }

    public MenuItemResponse getById(UUID id){
        return MenuItemResponse.from(findEntity(id));
    }

    private MenuItem findEntity(UUID id){
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Jelo nije pronadjeno: " + id));
    }

    public MenuItemResponse update(UUID id, MenuItem menuItem){
        MenuItem existing = findEntity(id);
        existing.setName(menuItem.getName());
        existing.setAvailable(menuItem.isAvailable());
        existing.setPrice(menuItem.getPrice());
        existing.setDescription(menuItem.getDescription());
        return MenuItemResponse.from(menuItemRepository.save(existing));
    }

    public void delete(UUID id){
        MenuItem existing = findEntity(id);
        menuItemRepository.delete(existing);
    }


}
