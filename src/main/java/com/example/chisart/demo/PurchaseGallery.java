package com.example.chisart.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "purchase_gallery")
public class PurchaseGallery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn
    private Customer customer;

    @ManyToOne
    private Gallery gallery;
    
    private int quantityOfGalleryBought;
    private double priceOfGallery;
    private double amount;

    @ManyToOne
    @JoinColumn(name = "sales_id")
    private Sale sale;


    public PurchaseGallery() {
    }


    public PurchaseGallery(Gallery gallery, int quantityOfGalleryBought, double priceOfGallery, double amount, Sale sale, Customer customer) {
       
        this.gallery = gallery;
        this.quantityOfGalleryBought = quantityOfGalleryBought;
        this.priceOfGallery = priceOfGallery;
        this.amount = amount;
        this.sale = sale;
        this.customer = customer;
    }

    public Long getId() {
        return id;
    }

   

    public Gallery getGallery() {
        return gallery;
    }

    public void setGallery(Gallery gallery) {
        this.gallery = gallery;
    }

    public int getQuantityOfGalleryBought() {
        return quantityOfGalleryBought;
    }

    public void setQuantityOfGalleryBought(int quantityOfGalleryBought) {
        this.quantityOfGalleryBought = quantityOfGalleryBought;
    }

    public double getPriceOfGallery() {
        return priceOfGallery;
    }

    public void setPriceOfGallery(double priceOfGallery) {
        this.priceOfGallery = priceOfGallery;
    }

    public double getAmount()
    {
        return amount;
    }

    public void setAmount(double amount)
    {
        this.amount = amount;
    }

    public Sale getSale() {
        return sale;
    }

    public void setSale(Sale sale) {
        this.sale = sale;
    }

    public Customer getCustomer()
    {
        return customer;
    }

    public void setCustomer(Customer customer)
    {
        this.customer = customer;
    }
}
