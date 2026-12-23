package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.entity.Restaurant;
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

    public RestaurantController(RestaurantService restaurantService){
        this.restaurantService = restaurantService;
    }

    @GetMapping
    public Page<Restaurant> getAll(@PageableDefault(size = 20, sort = "name") Pageable pageable){
        return restaurantService.getAll(pageable);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Restaurant create(@Valid @RequestBody Restaurant restaurant) {
        return restaurantService.create(restaurant);
    }

    @GetMapping("/{id}")
    public Restaurant getById(@PathVariable UUID id) {
        return restaurantService.getById(id);
    }

    @PutMapping("/{id}")
    public Restaurant update(@PathVariable UUID id, @Valid @RequestBody Restaurant restaurant) {
        return restaurantService.update(id, restaurant);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id){
        restaurantService.delete(id);
    }

}
