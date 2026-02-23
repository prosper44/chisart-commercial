package com.example.chisart.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.chisart.dto.CustomerRequestDto;
import com.example.chisart.dto.CustomerResponseDto;
import com.example.chisart.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService)
    {
        this.customerService = customerService;
    }

    @PostMapping
    public CustomerResponseDto create(@RequestBody CustomerRequestDto customerRequestDto)
    {
        return customerService.create(customerRequestDto);
    }

    @GetMapping
    public List<CustomerResponseDto> getAll()
    {
        return customerService.getAll();
    }
}
