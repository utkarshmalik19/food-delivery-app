package com.utkarsh.food_delivery_app.controller;

import com.utkarsh.food_delivery_app.entity.Address;
import com.utkarsh.food_delivery_app.entity.Restaurant;
import com.utkarsh.food_delivery_app.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/address")
@RequiredArgsConstructor
public class AddressController {
    private AddressService addressService;

    @GetMapping("/get/{id}")
    public ResponseEntity<Address> getAddress(@PathVariable Long id){
        return ResponseEntity.ok(addressService.getAddress(id));
    }
    @PostMapping("/add")
    public ResponseEntity<Address> addAddress(@RequestBody Address address){
        return ResponseEntity.ok(addressService.addAddress(address.getUser().getId(),address));
    }
    @GetMapping("/getAll/{userId}")
    public ResponseEntity<List<Address>> getAllUserAddresses(@PathVariable Long userId){
        return ResponseEntity.ok(addressService.getAddressesByUser(userId));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Address> updateAddress(@PathVariable Long id, @RequestBody Address address){
        return ResponseEntity.ok(addressService.updateAddress(id,address));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long id){
        addressService.deleteAddress(id);
        return ResponseEntity.ok().build();
    }

}
