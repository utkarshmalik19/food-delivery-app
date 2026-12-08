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
        return menuItemRepository.findById(id).orElseThrow();
    }

    @Override
    public List<MenuItem> getMenu(Long restaurantId, Boolean isAvailable) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    @Override
    public List<MenuItem> getMenuItemByCategory(Long restaurantId, String category) {
        List<MenuItem> menuItems = menuItemRepository.findByRestaurantId(restaurantId);
        return menuItems.stream().filter(menuItem -> menuItem.getCategory().equals(category)).toList();
    }

    @Override
    public MenuItem updateMenuItem(Long id, MenuItem updatedMenuItem) {
        MenuItem currentMenuItem = menuItemRepository.findById(id).orElseThrow();
        currentMenuItem.setRestaurant(updatedMenuItem.getRestaurant());
        currentMenuItem.setCategory(updatedMenuItem.getCategory());
        currentMenuItem.setName(updatedMenuItem.getName());
        currentMenuItem.setPrice(updatedMenuItem.getPrice());
        currentMenuItem.setDescription(updatedMenuItem.getDescription());
        currentMenuItem.setIsAvailable(updatedMenuItem.getIsAvailable());
        return currentMenuItem;
    }
}
