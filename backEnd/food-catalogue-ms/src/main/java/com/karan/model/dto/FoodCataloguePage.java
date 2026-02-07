package com.karan.model.dto;

import lombok.Data;

import java.util.List;

import com.karan.model.entity.FoodItem;

@Data
public class FoodCataloguePage {

    private List<FoodItem> foodItemsList;
    private Restaurant restaurant;

}
