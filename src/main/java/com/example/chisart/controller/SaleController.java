package com.example.chisart.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.chisart.dto.SalesRequestDto;
import com.example.chisart.dto.SalesResponseDto;
import com.example.chisart.service.SalesService;


@RestController
@RequestMapping("/sale")
public class SaleController {
    private final SalesService salesService;

    public SaleController(SalesService salesService)
    {
        this.salesService = salesService;
    }

    @PostMapping
    public SalesResponseDto create(@RequestBody SalesRequestDto salesRequestDto)
    {
        return salesService.create(salesRequestDto);
    }

    @GetMapping
    public List<SalesResponseDto> getAll()
    {
        return salesService.getAll();
    }
}
