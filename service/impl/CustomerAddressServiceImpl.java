package com.example.first.service.impl;

import com.example.first.entity.CustomerAddress;
import com.example.first.service.CustomerAddressService;
import com.example.first.service.AuditService;
import com.example.first.repository.CustomerAddressRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerAddressServiceImpl implements CustomerAddressService {
    
    @Autowired
    private CustomerAddressRepository repository;
    
    @Autowired
    private AuditService auditService;
    
    @Override
    public List<CustomerAddress> getAll() {
        return repository.findAll();
    }
    
    @Override
    public Optional<CustomerAddress> getById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    public CustomerAddress create(CustomerAddress address) {
        auditService.setDefaultAuditFields(address);
        return repository.save(address);
    }
    
    @Override
    public CustomerAddress update(Long id, CustomerAddress addressDetails) {
        return repository.findById(id)
            .map(address -> {
                address.setCustomerId(addressDetails.getCustomerId());
                address.setAddressType(addressDetails.getAddressType());
                address.setStreetAddress(addressDetails.getStreetAddress());
                address.setCity(addressDetails.getCity());
                address.setState(addressDetails.getState());
                address.setPostalCode(addressDetails.getPostalCode());
                address.setCountry(addressDetails.getCountry());
                auditService.updateAuditFields(address, addressDetails);
                return repository.save(address);
            })
            .orElseThrow(() -> new RuntimeException("Address not found with id: " + id));
    }
    
    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}