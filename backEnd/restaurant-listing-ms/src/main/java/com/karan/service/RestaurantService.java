package com.karan.service;

import java.util.List;
import com.karan.model.dto.RestaurantDTO;

public interface RestaurantService {

    List<RestaurantDTO> findAllRestaurants();

    RestaurantDTO addRestaurantInDB(RestaurantDTO restaurantDTO);

    RestaurantDTO fetchRestaurantById(Long id);

    RestaurantDTO updateRestaurant(Long id, RestaurantDTO restaurantDTO);

    void deleteRestaurant(Long id);
}
