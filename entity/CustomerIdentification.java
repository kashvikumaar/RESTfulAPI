package com.example.first.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer_identification")
public class CustomerIdentification extends BaseAuditEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "identification_id")
    private Long identificationId;
    
    @Column(name = "customer_id", nullable = false)
    private Long customerId;
    
    @Column(name = "identification_type", nullable = false, length = 50)
    private String identificationType;
    
    @Column(name = "identification_number", nullable = false, unique = true, length = 100)
    private String identificationNumber;
    
    @Column(name = "issued_date")
    private String issuedDate;
    
    @Column(name = "expiry_date")
    private String expiryDate;
    
    public CustomerIdentification() {}
    
    public CustomerIdentification(Long customerId, String identificationType, String identificationNumber) {
        this.customerId = customerId;
        this.identificationType = identificationType;
        this.identificationNumber = identificationNumber;
    }
    
    public Long getIdentificationId() {
        return identificationId;
    }
    
    public void setIdentificationId(Long identificationId) {
        this.identificationId = identificationId;
    }
    
    public Long getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
    
    public String getIdentificationType() {
        return identificationType;
    }
    
    public void setIdentificationType(String identificationType) {
        this.identificationType = identificationType;
    }
    
    public String getIdentificationNumber() {
        return identificationNumber;
    }
    
    public void setIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
    }
    
    public String getIssuedDate() {
        return issuedDate;
    }
    
    public void setIssuedDate(String issuedDate) {
        this.issuedDate = issuedDate;
    }
    
    public String getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(String expiryDate) {
        this.expiryDate = expiryDate;
    }
}