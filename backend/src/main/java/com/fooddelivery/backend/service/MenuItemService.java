package com.fooddelivery.backend.service;

import com.fooddelivery.backend.dto.MenuItemRequest;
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


    public MenuItemResponse create(UUID categoryId, MenuItemRequest request){
        Category category = categoryService.findEntity(categoryId);

        MenuItem menuItem = new MenuItem();
        menuItem.setCategory(category);
        menuItem.setName(request.name());
        menuItem.setAvailable(request.available());
        menuItem.setPrice(request.price());
        menuItem.setDescription(request.description());
        return MenuItemResponse.from(menuItemRepository.save(menuItem));
    }

    public MenuItemResponse getById(UUID id){
        return MenuItemResponse.from(findEntity(id));
    }

    private MenuItem findEntity(UUID id){
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Jelo nije pronadjeno: " + id));
    }

    public MenuItemResponse update(UUID id, MenuItemRequest request){
        MenuItem existing = findEntity(id);
        existing.setName(request.name());
        existing.setAvailable(request.available());
        existing.setPrice(request.price());
        existing.setDescription(request.description());
        return MenuItemResponse.from(menuItemRepository.save(existing));
    }

    public void delete(UUID id){
        MenuItem existing = findEntity(id);
        menuItemRepository.delete(existing);
    }


}
