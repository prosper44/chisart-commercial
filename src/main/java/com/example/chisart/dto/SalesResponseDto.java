package com.example.chisart.dto;

import java.util.List;

public class SalesResponseDto {
    private Long id;
    private String customerName;
    private List<String> galleryNames;
    private List<Integer> quantities;
    private int totalQuantity;
    private double totalAmount;
    
    public SalesResponseDto() {
    }
    public SalesResponseDto(Long id, String customerName, List<String> galleryNames, List<Integer> quantities,
          int totalQuantity,  double totalAmount) {
        this.id = id;
        this.customerName = customerName;
        this.galleryNames = galleryNames;
        this.quantities = quantities;
        this.totalQuantity = totalQuantity;
        this.totalAmount = totalAmount;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    public List<String> getGalleryNames() {
        return galleryNames;
    }
    public void setGalleryNames(List<String> galleryNames) {
        this.galleryNames = galleryNames;
    }
    public List<Integer> getQuantities() {
        return quantities;
    }
    public void setQuantities(List<Integer> quantities) {
        this.quantities = quantities;
    }

    public int getTotalQuantity()
    {
        return totalQuantity;
    }

    public void setTotalQuantity(int totalQuantity)
    {
        this.totalQuantity = totalQuantity;
    }
    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
