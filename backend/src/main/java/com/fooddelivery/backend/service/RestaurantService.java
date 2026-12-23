package com.fooddelivery.backend.service;

import com.fooddelivery.backend.entity.Restaurant;
import com.fooddelivery.backend.exception.NotFoundException;
import com.fooddelivery.backend.repository.RestaurantRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public Page<Restaurant> getAll(Pageable pageable) {
        return restaurantRepository.findAll(pageable);
    }

    public Restaurant create(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    public Restaurant getById(UUID id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Restoran nije pronadjen: " + id));
    }

    public Restaurant update(UUID id, Restaurant restaurant) {
        Restaurant existing = getById(id);
            existing.setName(restaurant.getName());
            existing.setAddress(restaurant.getAddress());
            existing.setPhone(restaurant.getPhone());
            existing.setOpen(restaurant.isOpen());
        return restaurantRepository.save(existing);
    }

    public void delete(UUID id){
        Restaurant existing = getById(id);
        restaurantRepository.delete(existing);
    }

}