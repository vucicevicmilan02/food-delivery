package com.fooddelivery.backend.dto;

import com.fooddelivery.backend.entity.MenuItem;

import java.math.BigDecimal;
import java.util.UUID;

public record MenuItemResponse(

            UUID id,
            String name,
            String description,
            BigDecimal price,
            boolean available,
            UUID categoryId
) {

    public static MenuItemResponse from(MenuItem item) {
        return new MenuItemResponse(
                item.getId(),
                item.getName(),
                item.getDescription(),
                item.getPrice(),
                item.isAvailable(),
                item.getCategory().getId()
        );
    }
}