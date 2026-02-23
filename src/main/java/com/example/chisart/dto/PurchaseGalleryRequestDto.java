package com.example.chisart.dto;

public class PurchaseGalleryRequestDto {
    
    private Long customerId;
    private Long galleryId;
    private int quantityBought;
    
    private Long saleId;


    public PurchaseGalleryRequestDto() {
    }


    public PurchaseGalleryRequestDto(Long customerId, Long galleryId, int quantityBought, Long saleId) {
        this.customerId = customerId;
        this.galleryId = galleryId;
        this.quantityBought = quantityBought;
        this.saleId = saleId;
        
    }
    public Long getCustomerId() {
        return customerId;
    }
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
    public Long getGalleryId() {
        return galleryId;
    }
    public void setGalleryId(Long galleryId) {
        this.galleryId = galleryId;
    }
    public int getQuantityBought() {
        return quantityBought;
    }
    public void setQuantityBought(int quantityBought) {
        this.quantityBought = quantityBought;
    }

    public Long getSaleId()
    {
        return saleId;
    }

    public void setSaleId(Long saleId)
    {
        this.saleId = saleId;
    }
  
}
