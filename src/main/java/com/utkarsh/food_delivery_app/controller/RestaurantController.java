package com.utkarsh.food_delivery_app.controller;

import com.utkarsh.food_delivery_app.dto.request.LoginRequest;
import com.utkarsh.food_delivery_app.entity.Restaurant;
import com.utkarsh.food_delivery_app.entity.User;
import com.utkarsh.food_delivery_app.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/restaurant")
@RequiredArgsConstructor
public class RestaurantController {
    private RestaurantService restaurantService;

    @GetMapping("/get/{id}")
    public ResponseEntity<Restaurant> getRestaurant(@PathVariable Long id){
        return ResponseEntity.ok(restaurantService.getRestaurantById(id));
    }
    @PostMapping("/add")
    public ResponseEntity<Restaurant> addRestaurant(@RequestParam Long ownerId,@RequestBody Restaurant restaurant){
        return ResponseEntity.ok(restaurantService.addRestaurant(ownerId,restaurant));
    }
    @GetMapping("/get")
    public ResponseEntity<List<Restaurant>> getAllRestaurant(){
        return ResponseEntity.ok(restaurantService.getAllRestaurants());
    }
    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> updateRestaurant(@PathVariable Long id,@RequestBody Restaurant updatedRestaurant){
        return ResponseEntity.ok(restaurantService.updateRestaurant(id,updatedRestaurant));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRestaurant(@PathVariable Long id){
        restaurantService.deleteRestaurant(id);
        return ResponseEntity.ok().build();
    }
}
