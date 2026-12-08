package com.utkarsh.food_delivery_app.controller;

import com.utkarsh.food_delivery_app.entity.MenuItem;
import com.utkarsh.food_delivery_app.service.MenuItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuItemController {
    private MenuItemService menuItemService;
    @GetMapping("/get/{id}")
    public ResponseEntity<MenuItem> getMenuItem(@PathVariable Long id){
        return ResponseEntity.ok(menuItemService.getMenuItemById(id));
    }

}
