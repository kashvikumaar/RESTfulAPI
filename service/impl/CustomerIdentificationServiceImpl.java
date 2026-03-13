package com.example.first.service.impl;

import com.example.first.entity.CustomerIdentification;
import com.example.first.service.CustomerIdentificationService;
import com.example.first.service.AuditService;
import com.example.first.repository.CustomerIdentificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerIdentificationServiceImpl implements CustomerIdentificationService {
    
    @Autowired
    private CustomerIdentificationRepository repository;
    
    @Autowired
    private AuditService auditService;
    
    @Override
    public List<CustomerIdentification> getAll() {
        return repository.findAll();
    }
    
    @Override
    public Optional<CustomerIdentification> getById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    public CustomerIdentification create(CustomerIdentification identification) {
        auditService.setDefaultAuditFields(identification);
        return repository.save(identification);
    }
    
    @Override
    public CustomerIdentification update(Long id, CustomerIdentification identificationDetails) {
        return repository.findById(id)
            .map(identification -> {
                identification.setCustomerId(identificationDetails.getCustomerId());
                identification.setIdentificationType(identificationDetails.getIdentificationType());
                identification.setIdentificationNumber(identificationDetails.getIdentificationNumber());
                identification.setIssuedDate(identificationDetails.getIssuedDate());
                identification.setExpiryDate(identificationDetails.getExpiryDate());
                auditService.updateAuditFields(identification, identificationDetails);
                return repository.save(identification);
            })
            .orElseThrow(() -> new RuntimeException("Identification not found with id: " + id));
    }
    
    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}