package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.dto.MenuItemRequest;
import com.fooddelivery.backend.dto.MenuItemResponse;
import com.fooddelivery.backend.entity.MenuItem;
import com.fooddelivery.backend.service.MenuItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api")
public class MenuItemController {

    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService){
        this.menuItemService = menuItemService;
    }

    @PostMapping("/categories/{id}/items")
    @ResponseStatus(HttpStatus.CREATED)
    public MenuItemResponse create(@PathVariable UUID id,@Valid @RequestBody MenuItemRequest menuItemRequest){
        return menuItemService.create(id, menuItemRequest);
    }

    @GetMapping("/menu-items/{id}")
    public MenuItemResponse getById(@PathVariable UUID id){
        return menuItemService.getById(id);
    }

    @PutMapping("/menu-items/{id}")
    public MenuItemResponse update(@PathVariable UUID id,@Valid @RequestBody MenuItemRequest menuItemRequest){
        return menuItemService.update(id,menuItemRequest);
    }

    @DeleteMapping("/menu-items/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id){
        menuItemService.delete(id);
    }

}
