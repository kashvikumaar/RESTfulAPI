package com.example.first.service;

import com.example.first.entity.CustomerIdentification;
import java.util.List;
import java.util.Optional;

public interface CustomerIdentificationService {
    List<CustomerIdentification> getAll();
    Optional<CustomerIdentification> getById(Long id);
    CustomerIdentification create(CustomerIdentification identification);
    CustomerIdentification update(Long id, CustomerIdentification identificationDetails);
    void delete(Long id);
}