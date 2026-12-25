package com.fooddelivery.backend.service;

import com.fooddelivery.backend.dto.RestaurantRequest;
import com.fooddelivery.backend.dto.RestaurantResponse;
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

    public Page<RestaurantResponse> getAll(Pageable pageable){
        return restaurantRepository.findAll(pageable)
                .map(rest -> RestaurantResponse.from(rest));
    }

    public RestaurantResponse create(RestaurantRequest request){
        Restaurant restaurant = new Restaurant();
        restaurant.setName(request.name());
        restaurant.setAddress(request.address());
        restaurant.setPhone(request.phone());
        restaurant.setOpen(request.open());
        return RestaurantResponse.from(restaurantRepository.save(restaurant));
    }

    public RestaurantResponse getById(UUID id){
        return RestaurantResponse.from(findEntity(id));
    }

    public RestaurantResponse update(UUID id, RestaurantRequest request){
        Restaurant existing = findEntity(id);
        existing.setName(request.name());
        existing.setAddress(request.address());
        existing.setPhone(request.phone());
        existing.setOpen(request.open());
        return RestaurantResponse.from(restaurantRepository.save(existing));
    }

    public void delete(UUID id){
        Restaurant existing = findEntity(id);
        restaurantRepository.delete(existing);
    }

    Restaurant findEntity(UUID id){
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Restoran nije pronadjen: " + id));
    }

}