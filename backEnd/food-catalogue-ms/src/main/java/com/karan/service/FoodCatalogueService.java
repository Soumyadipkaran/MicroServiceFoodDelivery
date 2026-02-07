package com.karan.service;

import java.util.List;

import com.karan.model.dto.FoodCataloguePage;
import com.karan.model.dto.FoodItemDTO;

public interface FoodCatalogueService {

    FoodItemDTO addFoodItem(FoodItemDTO foodItemDTO);

    FoodCataloguePage fetchFoodCataloguePageDetails(Long restaurantId);

    List<FoodItemDTO> fetchFoodItemsByRestaurant(Long restaurantId);

    FoodItemDTO updateFoodItem(Long id, FoodItemDTO foodItemDTO);

    void deleteFoodItem(Long id);
}
