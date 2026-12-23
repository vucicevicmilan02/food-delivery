package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.entity.Customer;
import com.fooddelivery.backend.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }

    @GetMapping
    public Page<Customer> getAll(@PageableDefault(size = 20, sort = "fullName") Pageable pageable){
        return customerService.getAll(pageable);
    }

    @GetMapping("/{id}")
    public Customer getById(@PathVariable UUID id){
        return customerService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Customer create(@Valid @RequestBody Customer customer){
        return customerService.create(customer);
    }

    @PutMapping("/{id}")
    public Customer update (@Valid @RequestBody Customer customer, @PathVariable UUID id){
        return customerService.update(id, customer);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id){
        customerService.delete(id);
    }
}
