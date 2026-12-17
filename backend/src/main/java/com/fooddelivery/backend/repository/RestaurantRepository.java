package com.fooddelivery.backend.repository;


import com.fooddelivery.backend.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RestaurantRepository extends JpaRepository<Restaurant,
                                                            UUID> {


}
