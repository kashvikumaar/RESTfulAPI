package com.example.first.service.impl;

import com.example.first.entity.CustomerProofOfId;
import com.example.first.service.CustomerProofOfIdService;
import com.example.first.service.AuditService;
import com.example.first.repository.CustomerProofOfIdRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerProofOfIdServiceImpl implements CustomerProofOfIdService {
    
    @Autowired
    private CustomerProofOfIdRepository repository;
    
    @Autowired
    private AuditService auditService;
    
    @Override
    public List<CustomerProofOfId> getAll() {
        return repository.findAll();
    }
    
    @Override
    public Optional<CustomerProofOfId> getById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    public CustomerProofOfId create(CustomerProofOfId proof) {
        auditService.setDefaultAuditFields(proof);
        return repository.save(proof);
    }
    
    @Override
    public CustomerProofOfId update(Long id, CustomerProofOfId proofDetails) {
        return repository.findById(id)
            .map(proof -> {
                proof.setCustomerId(proofDetails.getCustomerId());
                proof.setProofType(proofDetails.getProofType());
                proof.setProofNumber(proofDetails.getProofNumber());
                proof.setDocumentPath(proofDetails.getDocumentPath());
                auditService.updateAuditFields(proof, proofDetails);
                return repository.save(proof);
            })
            .orElseThrow(() -> new RuntimeException("Proof not found with id: " + id));
    }
    
    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}