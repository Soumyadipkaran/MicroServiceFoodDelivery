package com.karan.service;

import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.karan.mapper.FoodItemMapper;
import com.karan.model.dto.FoodCataloguePage;
import com.karan.model.dto.FoodItemDTO;
import com.karan.model.dto.Restaurant;
import com.karan.model.entity.FoodItem;
import com.karan.repository.FoodItemRepo;

@AllArgsConstructor
@Service
public class FoodCatalogueServiceImpl implements FoodCatalogueService {

    private final FoodItemRepo foodItemRepo;
    private final FoodItemMapper foodItemMapper;
    private final RestTemplate restTemplate;

    @Override
    public FoodItemDTO addFoodItem(FoodItemDTO foodItemDTO) {
        FoodItem foodItem = foodItemMapper.mapFoodItemDTOToFoodItem(foodItemDTO);
        FoodItem foodItemInDB = foodItemRepo.save(foodItem);
        return foodItemMapper.mapFoodItemToFoodItemDto(foodItemInDB);
    }

    @Override
    public FoodCataloguePage fetchFoodCataloguePageDetails(Long restaurantId) {
        List<FoodItem> foodItemList = fetchFoodItemList(restaurantId);
        Restaurant restaurant = fetchRestaurantDetailsFromRestaurantMS(restaurantId);
        return createFoodCataloguePage(foodItemList, restaurant);
    }

    @Override
    public List<FoodItemDTO> fetchFoodItemsByRestaurant(Long restaurantId) {
        return foodItemRepo.findByRestaurantId(restaurantId)
                .stream()
                .map(foodItemMapper::mapFoodItemToFoodItemDto)
                .collect(Collectors.toList());
    }

    @Override
    public FoodItemDTO updateFoodItem(Long id, FoodItemDTO foodItemDTO) {
        Optional<FoodItem> old = foodItemRepo.findById(id);
        if (old.isPresent()) {
            FoodItem item = foodItemMapper.mapFoodItemDTOToFoodItem(foodItemDTO);
            item.setId(id);
            FoodItem saved = foodItemRepo.save(item);
            return foodItemMapper.mapFoodItemToFoodItemDto(saved);
        }
        return null;
    }

    @Override
    public void deleteFoodItem(Long id) {
        foodItemRepo.deleteById(id);
    }

    private FoodCataloguePage createFoodCataloguePage(List<FoodItem> foodItemList, Restaurant restaurant) {
        FoodCataloguePage foodCataloguePage = new FoodCataloguePage();
        foodCataloguePage.setFoodItemsList(foodItemList);
        foodCataloguePage.setRestaurant(restaurant);
        return foodCataloguePage;
    }

    private Restaurant fetchRestaurantDetailsFromRestaurantMS(Long restaurantId) {
        return restTemplate.getForObject(
                "http://RESTAURANT-SERVICE/api/v1/restaurant/fetchById/" + restaurantId,
                Restaurant.class
        );
    }

    private List<FoodItem> fetchFoodItemList(Long restaurantId) {
        return foodItemRepo.findByRestaurantId(restaurantId);
    }
}
