package com.example.first.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer_detail")
public class CustomerDetail extends BaseAuditEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long customerId;
    
    @Column(name = "customer_name", nullable = false, length = 100)
    private String customerName;
    
    @Column(name = "customer_type", length = 50)
    private String customerType;
    
    @Column(name = "date_of_birth")
    private String dateOfBirth;
    
    public CustomerDetail() {}
    
    public CustomerDetail(String customerName, String customerType, String dateOfBirth) {
        this.customerName = customerName;
        this.customerType = customerType;
        this.dateOfBirth = dateOfBirth;
    }
    
    public Long getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public String getCustomerType() {
        return customerType;
    }
    
    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }
    
    public String getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
}