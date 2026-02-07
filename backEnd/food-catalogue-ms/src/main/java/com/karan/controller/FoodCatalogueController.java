package com.karan.controller;

import lombok.AllArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.karan.model.dto.FoodCataloguePage;
import com.karan.model.dto.FoodItemDTO;
import com.karan.service.FoodCatalogueService;

@CrossOrigin
@AllArgsConstructor
@RestController
@RequestMapping("/api/v1/foodCatalogue")
public class FoodCatalogueController {

    private final FoodCatalogueService foodCatalogueService;

    @PostMapping("/addFoodItem")
    public ResponseEntity<FoodItemDTO> addFoodItem(@RequestBody FoodItemDTO foodItemDTO){
        FoodItemDTO foodItemSaved = foodCatalogueService.addFoodItem(foodItemDTO);
        return new ResponseEntity<>(foodItemSaved, HttpStatus.CREATED);
    }

    @GetMapping("/fetchRestaurantAndFoodItemsById/{restaurantId}")
    public ResponseEntity<FoodCataloguePage> fetchRestaurantDetailsWithFoodMenu(@PathVariable Long restaurantId){
        FoodCataloguePage foodCataloguePage = foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId);
        return new ResponseEntity<>(foodCataloguePage, HttpStatus.OK);
    }

    @GetMapping("/fetchFoodItemsByRestaurant/{restaurantId}")
    public ResponseEntity<List<FoodItemDTO>> fetchFoodItemsByRestaurant(@PathVariable Long restaurantId){
        List<FoodItemDTO> list = foodCatalogueService.fetchFoodItemsByRestaurant(restaurantId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @PutMapping("/updateFoodItem/{id}")
    public ResponseEntity<FoodItemDTO> updateFoodItem(@PathVariable Long id, @RequestBody FoodItemDTO foodItemDTO){
        FoodItemDTO updated = foodCatalogueService.updateFoodItem(id, foodItemDTO);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @DeleteMapping("/deleteFoodItem/{id}")
    public ResponseEntity<Void> deleteFoodItem(@PathVariable Long id){
        foodCatalogueService.deleteFoodItem(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
