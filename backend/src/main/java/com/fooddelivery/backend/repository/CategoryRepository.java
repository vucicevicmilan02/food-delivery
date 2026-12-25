package com.fooddelivery.backend.repository;

import com.fooddelivery.backend.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    List<Category> findByRestaurantIdOrderByDisplayOrder(UUID restaurantId);

    @Query("""
        select c from Category c
        join fetch c.restaurant
        where c.restaurant.id = :restaurantId
        order by c.displayOrder
        """)
    List<Category> findWithRestaurant(@Param("restaurantId") UUID restaurantId);
}
