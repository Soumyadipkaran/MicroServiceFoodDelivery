package com.karan.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.karan.model.entity.FoodItem;

public interface FoodItemRepo extends JpaRepository<FoodItem, Long> {

    List<FoodItem> findByRestaurantId(Long restaurantId);

}
