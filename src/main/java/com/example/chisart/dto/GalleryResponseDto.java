package com.example.chisart.dto;

public class GalleryResponseDto {
    private Long id;
    private String portraitName;
    private String portraitSize;
    private int availableGallery;
    private double galleryPrice;


    public GalleryResponseDto() {
    }



    public GalleryResponseDto(Long id, String portraitName, String portraitSize, int availableGallery, double galleryPrice) {
        this.id = id;
        this.portraitName = portraitName;
        this.portraitSize = portraitSize;
        this.availableGallery = availableGallery;
        this.galleryPrice = galleryPrice;
    }

    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getPortraitName() {
        return portraitName;
    }
    public void setPortraitName(String portraitName) {
        this.portraitName = portraitName;
    }
    public String getPortraitSize() {
        return portraitSize;
    }
    public void setPortraitSize(String portraitSize) {
        this.portraitSize = portraitSize;
    }
    public int getAvailableGallery() {
        return availableGallery;
    }
    public void setAvailableGallery(int availableGallery) {
        this.availableGallery = availableGallery;
    }

    public double getGalleryPrice()
    {
        return galleryPrice;
    }

    public void setGalleryPrice(double galleryPrice)
    {
        this.galleryPrice = galleryPrice;
    }
}   

