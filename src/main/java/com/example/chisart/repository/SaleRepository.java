package com.example.chisart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.chisart.demo.Sale;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long> {
    
}
