package com.example.chisart.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.chisart.demo.Customer;
import com.example.chisart.dto.CustomerRequestDto;
import com.example.chisart.dto.CustomerResponseDto;
import com.example.chisart.repository.CustomerRepository;


@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository)
    {
        this.customerRepository = customerRepository;
    }

    public CustomerResponseDto create(CustomerRequestDto customerRequestDto)
    {
        Customer customer = new Customer();

        customer.setCustomerName(customerRequestDto.getCustomerName());
        customer.setAddress(customerRequestDto.getAddress());
        customer.setPhone(customerRequestDto.getPhone());
        customer.setGender(customerRequestDto.getGender());
        
        return mapToResponseDto(customerRepository.save(customer));
    }

    public List<CustomerResponseDto> getAll()
    {
        List<Customer> customers = customerRepository.findAll();
        return customers.stream().map(this::mapToResponseDto).collect(Collectors.toList());
        
    }

    public CustomerResponseDto mapToResponseDto(Customer customer)
    {
        CustomerResponseDto customerResponseDto = new CustomerResponseDto();

        customerResponseDto.setId(customer.getId());
        customerResponseDto.setCustomerName(customer.getCustomerName());
        customerResponseDto.setAddress(customer.getAddress());
        customerResponseDto.setPhone(customer.getPhone());
        customerResponseDto.setGender(customer.getGender());
        
        return customerResponseDto;
    }
}
