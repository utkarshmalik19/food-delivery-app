package com.utkarsh.food_delivery_app.service.impl;

import com.utkarsh.food_delivery_app.entity.Restaurant;
import com.utkarsh.food_delivery_app.entity.User;
import com.utkarsh.food_delivery_app.exception.ResourceNotFoundException;
import com.utkarsh.food_delivery_app.repository.RestaurantRepository;
import com.utkarsh.food_delivery_app.repository.UserRepository;
import com.utkarsh.food_delivery_app.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurantServiceImpl implements RestaurantService {
    private RestaurantRepository restaurantRepository;
    private UserRepository userRepository;

    //Add Restaurant
    @Override
    public Restaurant addRestaurant(Long ownerId, Restaurant restaurant) {
        User owner = userRepository.findById(ownerId).orElseThrow(() -> new ResourceNotFoundException("User",ownerId));
        restaurant.setOwner(owner);
        restaurant.setRating(0.0);
        return restaurantRepository.save(restaurant);
    }

    //Get Restaurant By Id
    @Override
    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id).orElseThrow();
    }

    //Get All Restaurants
    @Override
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    //Update Restaurant
    @Override
    @Transactional
    public Restaurant updateRestaurant(Long id, Restaurant updatedRestaurant) {
        Restaurant existing = restaurantRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Restaurant",id));
        existing.setName(updatedRestaurant.getName());
        existing.setRating(updatedRestaurant.getRating());
        existing.setAddress(updatedRestaurant.getAddress());
        existing.setCuisineType(updatedRestaurant.getCuisineType());
        existing.setDescription(updatedRestaurant.getDescription());
        existing.setMenuItems(updatedRestaurant.getMenuItems());

        return restaurantRepository.save(updatedRestaurant);
    }

    //Delete Restaurant
    @Override
    public void deleteRestaurant(Long id) {
        restaurantRepository.deleteById(id);
    }
}
