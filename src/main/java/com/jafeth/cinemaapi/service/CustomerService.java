package com.jafeth.cinemaapi.service;

import com.jafeth.cinemaapi.entity.Address;
import com.jafeth.cinemaapi.entity.Customer;
import com.jafeth.cinemaapi.exception.ResourceNotFoundException;
import com.jafeth.cinemaapi.repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private static final Logger logger = LoggerFactory.getLogger(CustomerService.class);
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer createCustomer(Customer customer) {

        if (customer.getAddresses() != null) {
            customer.getAddresses().forEach(address -> {
                address.setCustomer(customer);
            });
        }

        Customer saved = customerRepository.save(customer);
        logger.info("admin created customer {}", saved.getId());
        return saved;
    }
    // Uppdaterar kunduppgifter
    public Customer updateCustomer(Long customerId, Customer updatedCustomer) {

        // Hämtar befintlig kund
        Customer existing = getCustomerById(customerId);
        // Uppdaterar valda fält
        existing.setPersonalIdNumber(updatedCustomer.getPersonalIdNumber());
        existing.setUsername(updatedCustomer.getUsername());
        existing.setName(updatedCustomer.getName());

        Customer saved = customerRepository.save(existing);
        logger.info("admin updated customer {}", saved.getId());
        return saved;
    }

    //ar bort kund
    public void deleteCustomer(Long customerId) {
        Customer existing = getCustomerById(customerId);
        customerRepository.delete(existing);
        logger.info("admin deleted customer {}", customerId);
    }

    public Customer getCustomerById(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + customerId));
    }
}