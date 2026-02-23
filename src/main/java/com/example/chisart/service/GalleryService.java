package com.example.chisart.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.chisart.demo.Gallery;
import com.example.chisart.dto.GalleryRequestDto;
import com.example.chisart.dto.GalleryResponseDto;
import com.example.chisart.repository.GalleryRepository;

@Service
public class GalleryService {
    private final GalleryRepository galleryRepository;

    public GalleryService(GalleryRepository galleryRepository) {
        this.galleryRepository = galleryRepository;
    }

    public GalleryResponseDto create(GalleryRequestDto galleryRequestDto)
    {
        Gallery gallery = new Gallery();
        gallery.setPortraitName(galleryRequestDto.getPortraitName());
        gallery.setGalleryPrice(galleryRequestDto.getGalleryPrice());
        gallery.setPortraitSize(galleryRequestDto.getPortraitSize());
        gallery.setAvailableGallery(galleryRequestDto.getAvailableGallery());
        

        return mapToResponseDto(galleryRepository.save(gallery));
    }

    public List<GalleryResponseDto> getAll()
    {
        List<Gallery> gallery = galleryRepository.findAll();
        return gallery.stream().map(this::mapToResponseDto).collect(Collectors.toList());
    }

    public GalleryResponseDto mapToResponseDto(Gallery gallery)
    {
        GalleryResponseDto galleryResponseDto = new GalleryResponseDto();

        galleryResponseDto.setId(gallery.getId());
        galleryResponseDto.setPortraitName(gallery.getPortraitName());
        galleryResponseDto.setGalleryPrice(gallery.getGalleryPrice());
        galleryResponseDto.setPortraitSize(gallery.getPortraitSize());
        galleryResponseDto.setAvailableGallery(gallery.getAvailableGallery());

        return galleryResponseDto;
    }
    
}
