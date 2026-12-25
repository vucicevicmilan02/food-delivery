package com.fooddelivery.backend.controller;

import com.fooddelivery.backend.dto.CustomerRequest;
import com.fooddelivery.backend.dto.CustomerResponse;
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
    public Page<CustomerResponse> getAll(@PageableDefault(size = 20, sort = "fullName") Pageable pageable){
        return customerService.getAll(pageable);
    }

    @GetMapping("/{id}")
    public CustomerResponse getById(@PathVariable UUID id){
        return customerService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerResponse create(@Valid @RequestBody CustomerRequest request){
        return customerService.create(request);
    }

    @PutMapping("/{id}")
    public CustomerResponse update(@PathVariable UUID id, @Valid @RequestBody CustomerRequest request){
        return customerService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id){
        customerService.delete(id);
    }
}
