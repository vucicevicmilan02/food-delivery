package com.fooddelivery.backend.dto;

import com.fooddelivery.backend.entity.Category;

import java.util.UUID;

public record CategoryResponse(
        UUID id,
        UUID restaurantId,
        String name,
        Integer displayOrder
) {
    public static CategoryResponse from(Category cat){
        return new CategoryResponse(
                cat.getId(),
                cat.getRestaurant().getId(),
                cat.getName(),
                cat.getDisplayOrder()
        );
    }
}
