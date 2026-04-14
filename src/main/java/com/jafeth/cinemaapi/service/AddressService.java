package com.jafeth.cinemaapi.service;

import com.jafeth.cinemaapi.entity.Address;
import com.jafeth.cinemaapi.entity.Customer;
import com.jafeth.cinemaapi.exception.ResourceNotFoundException;
import com.jafeth.cinemaapi.repository.AddressRepository;
import com.jafeth.cinemaapi.repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AddressService {

    private static final Logger logger = LoggerFactory.getLogger(AddressService.class);

    private final AddressRepository addressRepository;
    private final CustomerRepository customerRepository;

    public AddressService(AddressRepository addressRepository, CustomerRepository customerRepository) {
        this.addressRepository = addressRepository;
        this.customerRepository = customerRepository;
    }

    public Address addAddress(Long customerId, Address address) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + customerId));

        address.setCustomer(customer);

        Address saved = addressRepository.save(address);
        logger.info("admin added address {} to customer {}", saved.getId(), customerId);
        return saved;
    }

    public void deleteAddress(Long customerId, Long addressId) {
        if (!customerRepository.existsById(customerId)) {
            throw new ResourceNotFoundException("Customer not found with id " + customerId);
        }

        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found with id " + addressId));

        if (address.getCustomer() == null || !address.getCustomer().getId().equals(customerId)) {
            throw new IllegalArgumentException("Address does not belong to customer");
        }

        addressRepository.delete(address);
        logger.info("admin deleted address {} from customer {}", addressId, customerId);
    }
}