package com.example.chisart.demo;



import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import jakarta.persistence.Table;


@Entity
@Table(name = "sale")
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Customer customer;

    private int quantityBought;
    private double totalAmount;

    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL )
    private List<PurchaseGallery> purchaseGalleries = new ArrayList<>();


    public Sale() {
    }


    public Sale(Customer customer, int quantityBought, double totalAmount,
            List<PurchaseGallery> purchaseGalleries) {
        this.customer = customer;
        this.quantityBought = quantityBought;
        this.totalAmount = totalAmount;
        this.purchaseGalleries = purchaseGalleries;
    }

    public Long getId()
    {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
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

    public List<PurchaseGallery> getPurchaseGalleries() {
        return purchaseGalleries;
    }

    public void setPurchaseGalleries(List<PurchaseGallery> purchaseGalleries) {
        this.purchaseGalleries = purchaseGalleries;
    }
}
