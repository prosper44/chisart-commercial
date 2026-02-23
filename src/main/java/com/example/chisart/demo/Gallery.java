package com.example.chisart.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "gallery")
public class Gallery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String portraitName;
    private String portraitSize;
    private int availableGallery;
    private double galleryPrice;


    public Gallery() {
    }


    public Gallery(String portraitName, String portraitSize, int availableGallery,double galleryPrice) {
        
        this.portraitName = portraitName;
        this.portraitSize = portraitSize;
        this.availableGallery = availableGallery;
        this.galleryPrice= galleryPrice;
    }
    public Long getId() {
        return id;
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

    public int getAvailableGallery()
    {
        return availableGallery;
    }

    public void setAvailableGallery(int availableGallery)
    {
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
