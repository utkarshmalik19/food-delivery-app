package com.utkarsh.food_delivery_app.service.impl;

import com.utkarsh.food_delivery_app.entity.Restaurant;
import com.utkarsh.food_delivery_app.entity.User;
import com.utkarsh.food_delivery_app.exception.ResourceNotFoundException;
import com.utkarsh.food_delivery_app.repository.RestaurantRepository;
import com.utkarsh.food_delivery_app.repository.UserRepository;
import com.utkarsh.food_delivery_app.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {
    private RestaurantRepository restaurantRepository;
    private UserRepository userRepository;
    @Override
    public Restaurant addRestaurant(Long ownerId, Restaurant restaurant) {
        User owner = userRepository.findById(ownerId).orElseThrow(() -> new ResourceNotFoundException("User",ownerId));
        restaurant.setOwner(owner);
        restaurant.setRating(0.0);
        return restaurantRepository.save(restaurant);
    }

    @Override
    public Restaurant getRestaurantById(Long id) {
        return null;
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        return List.of();
    }

    @Override
    public Restaurant updateRestaurant(Long id, Restaurant updatedRestaurant) {
        return null;
    }

    @Override
    public void deleteRestaurant() {

    }
}
