package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.dto.MenuResponse;
import com.fooddelivery.backend.dto.RestaurantRequest;
import com.fooddelivery.backend.dto.RestaurantResponse;
import com.fooddelivery.backend.entity.Restaurant;
import com.fooddelivery.backend.service.MenuService;
import com.fooddelivery.backend.service.RestaurantService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final MenuService menuService;

    public RestaurantController(RestaurantService restaurantService, MenuService menuService){
        this.restaurantService = restaurantService;
        this.menuService = menuService;
    }

    @GetMapping
    public Page<RestaurantResponse> getAll(@PageableDefault(size = 20, sort = "name") Pageable pageable){
        return restaurantService.getAll(pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RestaurantResponse create(@Valid @RequestBody RestaurantRequest request){
        return restaurantService.create(request);
    }

    @GetMapping("/{id}/menu")
    public MenuResponse getMenu(@PathVariable UUID id){
        return menuService.getMenu(id);
    }
    
    @GetMapping("/{id}")
    public RestaurantResponse getById(@PathVariable UUID id){
        return restaurantService.getById(id);
    }

    @PutMapping("/{id}")
    public RestaurantResponse update(@PathVariable UUID id, @Valid @RequestBody RestaurantRequest request){
        return restaurantService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id){
        restaurantService.delete(id);
    }

}
