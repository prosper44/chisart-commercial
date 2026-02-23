package com.example.chisart.service;

import java.util.ArrayList;
import java.util.List;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.chisart.demo.Customer;
import com.example.chisart.demo.Gallery;
import com.example.chisart.demo.PurchaseGallery;
import com.example.chisart.demo.Sale;
import com.example.chisart.dto.PurchaseGalleryRequestDto;
import com.example.chisart.dto.SalesRequestDto;
import com.example.chisart.dto.SalesResponseDto;
import com.example.chisart.repository.CustomerRepository;
import com.example.chisart.repository.GalleryRepository;

import com.example.chisart.repository.SaleRepository;


@Service
public class SalesService {
    private final SaleRepository salesRepository;
    private final CustomerRepository customerRepository;
    private final GalleryRepository galleryRepository;


    public SalesService(SaleRepository salesRepository, CustomerRepository customerRepository, GalleryRepository galleryRepository)
    {
        this.salesRepository = salesRepository;
        this.customerRepository = customerRepository;
        this.galleryRepository = galleryRepository;
       
    }

    @Transactional
    public SalesResponseDto create(SalesRequestDto salesRequestDto)
    {
        Customer customer = customerRepository.findById(salesRequestDto.getCustomerId()).orElseThrow(()->new RuntimeException("customer not found"));
        
        int totalQuantity = 0;
        double finalAmount = 0;

        List<String> galleryNames = new ArrayList<>();
        List<Integer> quantities = new ArrayList<>();

        List<PurchaseGallery> purchaseGalleries = new ArrayList<>();
        
        for(PurchaseGalleryRequestDto item : salesRequestDto.getPurchaseGalleryRequestDtos())
        {
            Gallery gallery = galleryRepository.findById(item.getGalleryId()).orElseThrow(()->new RuntimeException("gallery not found"));
            if(gallery.getAvailableGallery() < item.getQuantityBought())
            {
                throw new RuntimeException("not enough stock");
            }
            gallery.setAvailableGallery(gallery.getAvailableGallery() - item.getQuantityBought());
            galleryRepository.save(gallery);

            double amount = gallery.getGalleryPrice() * item.getQuantityBought();
            finalAmount += amount;

            totalQuantity += item.getQuantityBought();

            galleryNames.add(gallery.getPortraitName());
            quantities.add(item.getQuantityBought());

            PurchaseGallery purchaseGallery = new PurchaseGallery();
            purchaseGallery.setAmount(amount);
            purchaseGallery.setGallery(gallery);
            purchaseGallery.setQuantityOfGalleryBought(item.getQuantityBought());

            purchaseGalleries.add(purchaseGallery);
            
        }

        Sale sale = new Sale();
        
        sale.setCustomer(customer);
        sale.setQuantityBought(totalQuantity);
        sale.setTotalAmount(finalAmount);
        
        sale.setPurchaseGalleries(purchaseGalleries);

        purchaseGalleries.forEach(pi ->pi.setSale(sale));

        return mapToResponseDto(salesRepository.save(sale));
        
    }

    public List<SalesResponseDto> getAll()
    {
        List<Sale> sales = salesRepository.findAll();
        return sales.stream().map(this::mapToResponseDto).collect(Collectors.toList());
    }

    public SalesResponseDto mapToResponseDto(Sale sale)
    {
        List<String> galleryNames = sale.getPurchaseGalleries() == null ? new ArrayList<>() : sale.getPurchaseGalleries().stream().map(pi->pi.getGallery().getPortraitName()).collect(Collectors.toList());
        List<Integer> quantities = sale.getPurchaseGalleries() == null ? new ArrayList<>() : sale.getPurchaseGalleries().stream().map(pi->pi.getQuantityOfGalleryBought()).collect(Collectors.toList());

        SalesResponseDto salesResponseDto = new SalesResponseDto();

        salesResponseDto.setId(sale.getId());
        salesResponseDto.setCustomerName(sale.getCustomer().getCustomerName());
        salesResponseDto.setGalleryNames(galleryNames);
        salesResponseDto.setQuantities(quantities);
        salesResponseDto.setTotalQuantity(sale.getQuantityBought());
        salesResponseDto.setTotalAmount(sale.getTotalAmount());

        return salesResponseDto;
    }


}
