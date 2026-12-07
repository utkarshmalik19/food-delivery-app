package com.utkarsh.food_delivery_app.service.impl;

import com.utkarsh.food_delivery_app.entity.MenuItem;
import com.utkarsh.food_delivery_app.repository.MenuItemRepository;
import com.utkarsh.food_delivery_app.repository.RestaurantRepository;
import com.utkarsh.food_delivery_app.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemServiceImpl implements MenuItemService {
    private MenuItemRepository menuItemRepository;
    private RestaurantRepository restaurantRepository;
    @Override
    public MenuItem addMenuItem(Long restaurantId, MenuItem item) {
        item.setRestaurant(restaurantRepository.findById(restaurantId).orElseThrow());
        return menuItemRepository.save(item);
    }

    @Override
    public MenuItem getMenuItemById(Long id) {
        return null;
    }

    @Override
    public List<MenuItem> getMenu(Long restaurantId, Boolean isAvailable) {
        return List.of();
    }

    @Override
    public List<MenuItem> getMenuItemByCategory(Long restaurantId, String category) {
        return List.of();
    }

    @Override
    public MenuItem updateMenuItem(Long id, MenuItem updatedMenuItem) {
        return null;
    }
}
