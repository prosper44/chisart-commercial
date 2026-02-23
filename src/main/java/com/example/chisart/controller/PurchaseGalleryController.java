package com.example.chisart.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.chisart.dto.PurchaseGalleryRequestDto;
import com.example.chisart.dto.PurchaseGalleryResponseDto;
import com.example.chisart.service.PurchaseGalleryService;


@RestController
@RequestMapping("/purchaseGalleries")
public class PurchaseGalleryController {
    private final PurchaseGalleryService purchaseGalleryService;

    public PurchaseGalleryController(PurchaseGalleryService purchaseGalleryService)
    {
        this.purchaseGalleryService = purchaseGalleryService;
    }

    @PostMapping
    public PurchaseGalleryResponseDto create(@RequestBody PurchaseGalleryRequestDto purchaseGalleryRequestDto)
    {
        return purchaseGalleryService.create(purchaseGalleryRequestDto);
    }

    @GetMapping
    public List<PurchaseGalleryResponseDto> getAll()
    {
        return purchaseGalleryService.getAll();
    }
}
