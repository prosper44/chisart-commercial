package com.example.chisart.dto;

public class PurchaseGalleryResponseDto {
    private Long id;
    
    private String galleryName;
    private int quantityBought;
    private double totalAmount;


    public PurchaseGalleryResponseDto() {
    }
    
    public PurchaseGalleryResponseDto(Long id, String galleryName, int quantityBought,
            double totalAmount) {
        this.id = id;
        
        this.galleryName = galleryName;
        this.quantityBought = quantityBought;
        this.totalAmount = totalAmount;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
  
    public String getGalleryName() {
        return galleryName;
    }
    public void setGalleryName(String galleryName) {
        this.galleryName = galleryName;
    }
    public int getQuantityBought() {
        return quantityBought;
    }
    public void setQuantityBought(int quantityBought) {
        this.quantityBought = quantityBought;
    }
    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
