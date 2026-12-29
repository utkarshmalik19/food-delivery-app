package com.utkarsh.food_delivery_app.service.impl;

import com.utkarsh.food_delivery_app.entity.MenuItem;
import com.utkarsh.food_delivery_app.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemServiceImpl implements MenuItemService {

    //Add Menu Item
    @Override
    public MenuItem addMenuItem(Long restaurantId, MenuItem item) {
        return null;
    }

    //Get Menu Item By Id
    @Override
    public MenuItem getMenuItemById(Long id) {
        return null;
    }

    //Get Menu By Restaurant Id
    @Override
    public List<MenuItem> getMenu(Long restaurantId, Boolean isAvailable) {
        return List.of();
    }

    //Get Menu Item By Category
    @Override
    public List<MenuItem> getMenuItemByCategory(Long restaurantId, String category) {
        return List.of();
    }

    //Update Menu Item
    @Override
    public MenuItem updateMenuItem(Long id, MenuItem updatedMenuItem) {
        return null;
    }
}
