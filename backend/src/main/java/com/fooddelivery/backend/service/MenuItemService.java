package com.fooddelivery.backend.service;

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


    public MenuItem create(UUID categoryId, MenuItem menuItem){
        Category category = categoryService.getById(categoryId);
        menuItem.setCategory(category);
        return menuItemRepository.save(menuItem);
    }

    public MenuItem getById(UUID id){
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Jelo nije pronadjeno: " + id));
    }

    public MenuItem update(UUID id, MenuItem menuItem){
        MenuItem existing = getById(id);
        existing.setName(menuItem.getName());
        existing.setAvailable(menuItem.isAvailable());
        existing.setPrice(menuItem.getPrice());
        existing.setDescription(menuItem.getDescription());
        return menuItemRepository.save(existing);
    }

    public void delete(UUID id){
        MenuItem existing = getById(id);
        menuItemRepository.delete(existing);
    }


}
