package com.karan.service;

import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.karan.mapper.RestaurantMapper;
import com.karan.model.dto.RestaurantDTO;
import com.karan.model.entity.Restaurant;
import com.karan.repository.RestaurantRepo;

@AllArgsConstructor
@Service
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepo restaurantRepo;
    private final RestaurantMapper restaurantMapper;

    @Override
    public List<RestaurantDTO> findAllRestaurants() {
        List<Restaurant> restaurants = restaurantRepo.findAll();
        return restaurants.stream()
                .map(r -> restaurantMapper.mapRestaurantToRestaurantDTO(r))
                .collect(Collectors.toList());
    }

    @Override
    public RestaurantDTO addRestaurantInDB(RestaurantDTO restaurantDTO) {
        Restaurant restaurant = restaurantRepo.save(
                restaurantMapper.mapRestaurantDTOToRestaurant(restaurantDTO)
        );
        return restaurantMapper.mapRestaurantToRestaurantDTO(restaurant);
    }

    @Override
    public RestaurantDTO fetchRestaurantById(Long id) {
        Optional<Restaurant> restaurant = restaurantRepo.findById(id);
        if (restaurant.isPresent()) {
            return restaurantMapper.mapRestaurantToRestaurantDTO(restaurant.get());
        }
        return null;
    }

    @Override
    public RestaurantDTO updateRestaurant(Long id, RestaurantDTO restaurantDTO) {
        Optional<Restaurant> old = restaurantRepo.findById(id);
        if (old.isPresent()) {
            Restaurant restaurant = restaurantMapper.mapRestaurantDTOToRestaurant(restaurantDTO);
            restaurant.setId(id);
            Restaurant saved = restaurantRepo.save(restaurant);
            return restaurantMapper.mapRestaurantToRestaurantDTO(saved);
        }
        return null;
    }

    @Override
    public void deleteRestaurant(Long id) {
        restaurantRepo.deleteById(id);
    }
}
