package com.example.chisart.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.chisart.demo.Customer;
import com.example.chisart.demo.Gallery;
import com.example.chisart.demo.PurchaseGallery;
import com.example.chisart.demo.Sale;
import com.example.chisart.dto.PurchaseGalleryRequestDto;
import com.example.chisart.dto.PurchaseGalleryResponseDto;
import com.example.chisart.repository.CustomerRepository;
import com.example.chisart.repository.GalleryRepository;
import com.example.chisart.repository.PurchaseGalleryRepository;
import com.example.chisart.repository.SaleRepository;

@Service
public class PurchaseGalleryService {
    private final PurchaseGalleryRepository purchaseGalleryRepository;

    private final GalleryRepository galleryRepository;
    private final CustomerRepository customerRepository;
    private final SaleRepository saleRepository;

    public PurchaseGalleryService(PurchaseGalleryRepository purchaseGalleryRepository,GalleryRepository galleryRepository, CustomerRepository customerRepository, SaleRepository saleRepository)
    {
        this.purchaseGalleryRepository = purchaseGalleryRepository;
       
        this.galleryRepository = galleryRepository;
        this.customerRepository = customerRepository;
        this.saleRepository = saleRepository;
    }

    @Transactional    
    public PurchaseGalleryResponseDto create(PurchaseGalleryRequestDto purchaseGalleryRequestDto)
    {
        Customer customer = customerRepository.findById(purchaseGalleryRequestDto.getCustomerId()).orElseThrow(()->new RuntimeException("customer not found"));
        
        Gallery gallery = galleryRepository.findById(purchaseGalleryRequestDto.getGalleryId()).orElseThrow(()->new RuntimeException("gallery not found"));

        Sale sale = saleRepository.findById(purchaseGalleryRequestDto.getSaleId()).orElseThrow(()->new RuntimeException("sales not found"));

        PurchaseGallery purchaseGallery = new PurchaseGallery();

        
        if(gallery.getAvailableGallery() < purchaseGalleryRequestDto.getQuantityBought())
        {
            throw new RuntimeException("No enough gallery");
        }
        gallery.setAvailableGallery(gallery.getAvailableGallery() - purchaseGalleryRequestDto.getQuantityBought());
        galleryRepository.save(gallery);

        double subTotal = gallery.getGalleryPrice() * purchaseGalleryRequestDto.getQuantityBought();
        purchaseGallery.setAmount(subTotal);
        purchaseGallery.setQuantityOfGalleryBought(purchaseGalleryRequestDto.getQuantityBought());

        purchaseGallery.setGallery(gallery);
        purchaseGallery.setCustomer(customer);
        purchaseGallery.setSale(sale);

        return mapToResponseDto(purchaseGalleryRepository.save(purchaseGallery));
    }

    
    public List<PurchaseGalleryResponseDto> getAll()
    {
        List<PurchaseGallery> purchaseGallery = purchaseGalleryRepository.findAll();
        return purchaseGallery.stream().map(this::mapToResponseDto).collect(Collectors.toList());
    }

    public PurchaseGalleryResponseDto mapToResponseDto(PurchaseGallery purchaseGallery)
    {
        PurchaseGalleryResponseDto purchaseGalleryResponseDto = new PurchaseGalleryResponseDto();
        purchaseGalleryResponseDto.setId(purchaseGallery.getId());
        purchaseGalleryResponseDto.setGalleryName(purchaseGallery.getGallery().getPortraitName());
        purchaseGalleryResponseDto.setQuantityBought(purchaseGallery.getQuantityOfGalleryBought());
        purchaseGalleryResponseDto.setTotalAmount(purchaseGallery.getAmount());
       

        return purchaseGalleryResponseDto;
    }
}
