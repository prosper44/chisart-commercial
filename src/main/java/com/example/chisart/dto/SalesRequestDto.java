package com.example.chisart.dto;

import java.util.ArrayList;
import java.util.List;



public class SalesRequestDto {
    private Long customerId;



    
 
    
    private List<PurchaseGalleryRequestDto> purchaseGalleryRequestDtos = new ArrayList<>();




      public SalesRequestDto() {
    }

    public SalesRequestDto(Long customerId,List<PurchaseGalleryRequestDto> purchaseGalleryRequestDtos) {
        this.customerId = customerId;
       
      
      
        this.purchaseGalleryRequestDtos = purchaseGalleryRequestDtos;
    }
    
    public Long getCustomerId() {
        return customerId;
    }


    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

   

  

   

    public List<PurchaseGalleryRequestDto> getPurchaseGalleryRequestDtos() {
        return purchaseGalleryRequestDtos;
    }


    public void setPurchaseGalleryRequestDtos(List<PurchaseGalleryRequestDto> purchaseGalleryRequestDtos) {
        this.purchaseGalleryRequestDtos = purchaseGalleryRequestDtos;
    }

  


    


    
}
