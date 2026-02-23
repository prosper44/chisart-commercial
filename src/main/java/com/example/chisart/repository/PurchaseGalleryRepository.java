package com.example.chisart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.chisart.demo.PurchaseGallery;


@Repository
public interface PurchaseGalleryRepository extends JpaRepository<PurchaseGallery, Long> {
    
}
