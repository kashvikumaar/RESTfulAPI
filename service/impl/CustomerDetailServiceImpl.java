package com.example.first.service.impl;

import com.example.first.entity.CustomerDetail;
import com.example.first.repository.CustomerDetailRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.example.first.service.CustomerDetailService;
import com.example.first.service.AuditService;

@Service
public class CustomerDetailServiceImpl implements CustomerDetailService {
    
    @Autowired
    private CustomerDetailRepository repository;
    
    @Autowired
    private AuditService auditService;
    
    @Override
    public List<CustomerDetail> getAllCustomers() {
        return repository.findAll();
    }
    
    @Override
    public Optional<CustomerDetail> getCustomerById(Long id) {
        return repository.findById(id);
    }
    
    @Override
    public CustomerDetail createCustomer(CustomerDetail customer) {
        auditService.setDefaultAuditFields(customer);
        return repository.save(customer);
    }
    
    @Override
    public CustomerDetail updateCustomer(Long id, CustomerDetail customerDetails) {
        return repository.findById(id)
            .map(customer -> {
                customer.setCustomerName(customerDetails.getCustomerName());
                customer.setCustomerType(customerDetails.getCustomerType());
                customer.setDateOfBirth(customerDetails.getDateOfBirth());
                auditService.updateAuditFields(customer, customerDetails);
                return repository.save(customer);
            })
            .orElseThrow(() -> new RuntimeException("Customer not found with id: " + id));
    }
    
    @Override
    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }
}