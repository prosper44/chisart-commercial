package com.example.chisart.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.chisart.dto.GalleryRequestDto;
import com.example.chisart.dto.GalleryResponseDto;
import com.example.chisart.service.GalleryService;


@RestController
@RequestMapping("/galleries")
public class GalleryController {
    private final GalleryService galleryService;

    public GalleryController(GalleryService galleryService)
    {
        this.galleryService = galleryService;
    }

    @PostMapping
    public GalleryResponseDto create(@RequestBody GalleryRequestDto galleryRequestDto)
    {
        return galleryService.create(galleryRequestDto);
    }

    @GetMapping
    public List<GalleryResponseDto> getAll()
    {
        return galleryService.getAll();
    }
}
