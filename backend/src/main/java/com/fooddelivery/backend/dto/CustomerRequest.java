package com.fooddelivery.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CustomerRequest(

        @NotBlank
        @Size(max = 120)
        String fullName,

        @Email
        @NotBlank
        @Size(max = 160)
        String email,

        @Size(max = 30)
        String phone,

        @NotBlank
        @Size(max = 200)
        String address
) {
}
