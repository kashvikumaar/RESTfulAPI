package com.example.first.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer_contact_information")
public class CustomerContactInformation extends BaseAuditEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contact_id")
    private Long contactId;
    
    @Column(name = "customer_id", nullable = false)
    private Long customerId;
    
    @Column(name = "email", length = 100)
    private String email;
    
    @Column(name = "phone_number", length = 20)
    private String phoneNumber;
    
    @Column(name = "alternate_phone_number", length = 20)
    private String alternatePhoneNumber;
    
    public CustomerContactInformation() {}
    
    public CustomerContactInformation(Long customerId, String email, String phoneNumber) {
        this.customerId = customerId;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    
    public Long getContactId() {
        return contactId;
    }
    
    public void setContactId(Long contactId) {
        this.contactId = contactId;
    }
    
    public Long getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    
    public String getAlternatePhoneNumber() {
        return alternatePhoneNumber;
    }
    
    public void setAlternatePhoneNumber(String alternatePhoneNumber) {
        this.alternatePhoneNumber = alternatePhoneNumber;
    }
}