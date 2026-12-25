package com.fooddelivery.backend.service;

import com.fooddelivery.backend.dto.CustomerRequest;
import com.fooddelivery.backend.dto.CustomerResponse;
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

    public Page<CustomerResponse> getAll(Pageable pageable){
        return customerRepository.findAll(pageable)
                .map(customer -> CustomerResponse.from(customer));
    }

    public CustomerResponse getById(UUID id){
        return CustomerResponse.from(findEntity(id));
    }

    public CustomerResponse create(CustomerRequest request){
        Customer customer = new Customer();
        customer.setFullName(request.fullName());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());
        customer.setAddress(request.address());
        return CustomerResponse.from(customerRepository.save(customer));
    }

    public CustomerResponse update(UUID id, CustomerRequest request){
        Customer existing = findEntity(id);
        existing.setFullName(request.fullName());
        existing.setEmail(request.email());
        existing.setPhone(request.phone());
        existing.setAddress(request.address());
        return CustomerResponse.from(customerRepository.save(existing));
    }

    public void delete(UUID id){
        Customer existing = findEntity(id);
        customerRepository.delete(existing);
    }

    private Customer findEntity(UUID id){
        return customerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Kupac nije pronadjen: " + id));
    }

}
