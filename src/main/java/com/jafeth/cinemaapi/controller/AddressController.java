package com.jafeth.cinemaapi.controller;

import com.jafeth.cinemaapi.entity.Address;
import com.jafeth.cinemaapi.service.AddressService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/v1/customers/{customerId}/addresses")
public class AddressController {

    private final AddressService addressService;

    //konstruktor injection
    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    //skapar ny adress för den kund
    @PostMapping
    public ResponseEntity<Address> addAddress(@PathVariable Long customerId,
                                              @RequestBody Address address) {
        Address saved = addressService.addAddress(customerId, address);
        return ResponseEntity.created(
                URI.create("/api/v1/customers/" + customerId + "/addresses/" + saved.getId())
        ).body(saved);
    }

    //tar bort adress från kund
    @DeleteMapping("/{addressId}")
    public ResponseEntity<Void> deleteAddress(@PathVariable Long customerId,
                                              @PathVariable Long addressId) {
        addressService.deleteAddress(customerId, addressId);
        return ResponseEntity.noContent().build();
    }
}