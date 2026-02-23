package com.example.chisart.dto;

public class GalleryRequestDto {
   

    private Long galleryId;
    private String portraitName;
    
    private int availableGallery;
    private String portraitSize;
    private double galleryPrice;
   


     public GalleryRequestDto() {
    }

    
    public GalleryRequestDto(Long galleryId, String portraitName, String portraitSize,int availableGallery, double galleryPrice) {
        this.galleryId = galleryId;
        this.portraitName = portraitName;
        this.portraitSize = portraitSize;
        this.availableGallery = availableGallery;
        this.galleryPrice = galleryPrice;
    }
    public Long getGalleryId() {
        return galleryId;
    }
    public void setGalleryId(Long galleryId) {
        this.galleryId = galleryId;
    }

    public String getPortraitName()
    {
        return portraitName;
    }

    public void setPortraitName(String portraitName)
    {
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
