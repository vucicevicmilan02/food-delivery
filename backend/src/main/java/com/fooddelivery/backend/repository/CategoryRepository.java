package com.fooddelivery.backend.repository;

import com.fooddelivery.backend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    List<Category> findByRestaurantIdOrderByDisplayOrder(UUID restaurantId);
}
