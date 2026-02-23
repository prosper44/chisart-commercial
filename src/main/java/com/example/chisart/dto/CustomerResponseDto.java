package com.example.chisart.dto;

public class CustomerResponseDto {
    private Long id;

    private String customerName;
    private String phone;
    private String address;
    private String gender;


    public CustomerResponseDto() {
    }

    public CustomerResponseDto(Long id, String customerName, String phone, String address, String gender) {
        this.id = id;
        this.customerName = customerName;
        this.phone = phone;
        this.address = address;
        this.gender = gender;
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
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
}
