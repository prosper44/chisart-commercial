package com.example.chisart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.chisart.demo.Gallery;

@Repository
public interface GalleryRepository extends JpaRepository<Gallery, Long> {
    
}
