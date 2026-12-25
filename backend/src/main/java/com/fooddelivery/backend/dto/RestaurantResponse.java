package com.fooddelivery.backend.dto;

import com.fooddelivery.backend.entity.Restaurant;

import java.time.LocalDateTime;
import java.util.UUID;

public record RestaurantResponse(
        UUID id,
        String name,
        String address,
        String phone,
        Boolean open,
        LocalDateTime createdAt
) {
    public static RestaurantResponse from(Restaurant rest){
        return new RestaurantResponse(
        rest.getId(),
        rest.getName(),
        rest.getAddress(),
        rest.getPhone(),
        rest.isOpen(),
        rest.getCreatedAt()
        );
    }
}
