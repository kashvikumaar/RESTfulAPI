package com.example.first.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "customer_proof_of_id")
public class CustomerProofOfId extends BaseAuditEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "proof_id")
    private Long proofId;
    
    @Column(name = "customer_id", nullable = false)
    private Long customerId;
    
    @Column(name = "proof_type", nullable = false, length = 50)
    private String proofType;
    
    @Column(name = "proof_number", nullable = false, length = 100)
    private String proofNumber;
    
    @Column(name = "document_path", length = 255)
    private String documentPath;
    
    public CustomerProofOfId() {}
    
    public CustomerProofOfId(Long customerId, String proofType, String proofNumber) {
        this.customerId = customerId;
        this.proofType = proofType;
        this.proofNumber = proofNumber;
    }
    
    public Long getProofId() {
        return proofId;
    }
    
    public void setProofId(Long proofId) {
        this.proofId = proofId;
    }
    
    public Long getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
    
    public String getProofType() {
        return proofType;
    }
    
    public void setProofType(String proofType) {
        this.proofType = proofType;
    }
    
    public String getProofNumber() {
        return proofNumber;
    }
    
    public void setProofNumber(String proofNumber) {
        this.proofNumber = proofNumber;
    }
    
    public String getDocumentPath() {
        return documentPath;
    }
    
    public void setDocumentPath(String documentPath) {
        this.documentPath = documentPath;
    }
}