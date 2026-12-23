package com.fooddelivery.backend.service;

import com.fooddelivery.backend.entity.Customer;
import com.fooddelivery.backend.exception.NotFoundException;
import com.fooddelivery.backend.repository.CustomerRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    public Page<Customer> getAll(Pageable pageable){
        return customerRepository.findAll(pageable);
    }

    public Customer getById(UUID id){
        return customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Kupac nije pronadjen: " + id));
    }

    public Customer create(Customer customer){
        return customerRepository.save(customer);
    }

    public Customer update(UUID id, Customer customer){
        Customer existing = getById(id);
            existing.setFullName(customer.getFullName());
            existing.setEmail(customer.getEmail());
            existing.setPhone(customer.getPhone());
            existing.setAddress(customer.getAddress());
        return customerRepository.save(existing);
    }

    public void delete(UUID id){
        Customer existing = getById(id);
        customerRepository.delete(existing);
    }

}
