package com.fooddelivery.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record MenuItemRequest(
        @NotBlank
        @Size(max = 120)
        String name,

        String description,

        @NotNull
        @Positive
        BigDecimal price,


        @NotNull
        Boolean available
) {
}
