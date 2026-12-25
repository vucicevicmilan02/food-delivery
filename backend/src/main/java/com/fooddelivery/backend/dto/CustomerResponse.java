package com.fooddelivery.backend.dto;

import com.fooddelivery.backend.entity.Customer;

import java.util.UUID;

public record CustomerResponse(
        UUID id,
        String fullName,
        String email,
        String phone,
        String address
) {

    public static CustomerResponse from(Customer customer){
        return new CustomerResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getAddress()
        );
    }
}
