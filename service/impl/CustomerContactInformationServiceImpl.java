package com.example.first.service.impl;

import com.example.first.entity.CustomerContactInformation;
import com.example.first.service.CustomerContactInformationService;
import com.example.first.service.AuditService;
import com.example.first.repository.CustomerContactInformationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerContactInformationServiceImpl implements CustomerContactInformationService {
    
    @Autowired
    private CustomerContactInformationRepository repository;
    
    @Autowired
    private AuditService auditService;
    
    @Override
    public List<CustomerContactInformation> getAll() {
        return repository.findAll();
    }
    
    @Override
    public Optional<CustomerContactInformation> getById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    public CustomerContactInformation create(CustomerContactInformation contact) {
        auditService.setDefaultAuditFields(contact);
        return repository.save(contact);
    }
    
    @Override
    public CustomerContactInformation update(Long id, CustomerContactInformation contactDetails) {
        return repository.findById(id)
            .map(contact -> {
                contact.setCustomerId(contactDetails.getCustomerId());
                contact.setEmail(contactDetails.getEmail());
                contact.setPhoneNumber(contactDetails.getPhoneNumber());
                contact.setAlternatePhoneNumber(contactDetails.getAlternatePhoneNumber());
                auditService.updateAuditFields(contact, contactDetails);
                return repository.save(contact);
            })
            .orElseThrow(() -> new RuntimeException("Contact not found with id: " + id));
    }
    
    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}