package com.utkarsh.food_delivery_app.service.impl;

import com.utkarsh.food_delivery_app.entity.Address;
import com.utkarsh.food_delivery_app.entity.enums.AddressType;
import com.utkarsh.food_delivery_app.exception.ResourceAlreadyExistsException;
import com.utkarsh.food_delivery_app.repository.AddressRepository;
import com.utkarsh.food_delivery_app.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {
    AddressRepository addressRepository;

    //Adding User Address
    @Override
    public Address addAddress(Long userId, Address address) {
        Address userAddress = addressRepository.findByIdAndUserId(userId,address.getId());
        if(userAddress==null){
            throw new ResourceAlreadyExistsException("Address",address.getId());
        }
        return addressRepository.save(address);
    }

    //Fetching User Address by Address ID
    @Override
    public Address getAddress(Long addressId) {
        return addressRepository.findById(addressId).orElseThrow();
    }

    //Fetching Address by User
    @Override
    public List<Address> getAddressesByUser(Long userId) {
        return addressRepository.findByUserId(userId);
    }

    //Updating User Address
    @Override
    public Address updateAddress(Long addressId, Address updatedAddress) {
        Address currentAddress = addressRepository.findById(addressId).orElseThrow();
        currentAddress.setAddressLine(updatedAddress.getAddressLine());
        currentAddress.setAddressType(updatedAddress.getAddressType());
        currentAddress.setCity(updatedAddress.getCity());
        currentAddress.setState(updatedAddress.getState());
        currentAddress.setPincode(updatedAddress.getPincode());
        return addressRepository.save(updatedAddress);
    }

    //Deleting User Address
    @Override
    public void deleteAddress(Long addressId) {
        addressRepository.deleteById(addressId);
    }
}
