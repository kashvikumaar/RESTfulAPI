package com.example.first.service;

import com.example.first.entity.CustomerContactInformation;
import java.util.List;
import java.util.Optional;

public interface CustomerContactInformationService {
    List<CustomerContactInformation> getAll();
    Optional<CustomerContactInformation> getById(Long id);
    CustomerContactInformation create(CustomerContactInformation contact);
    CustomerContactInformation update(Long id, CustomerContactInformation contactDetails);
    void delete(Long id);
}