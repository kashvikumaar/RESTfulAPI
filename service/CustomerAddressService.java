package com.example.first.service;

import com.example.first.entity.CustomerAddress;
import java.util.List;
import java.util.Optional;

public interface CustomerAddressService {
    List<CustomerAddress> getAll();
    Optional<CustomerAddress> getById(Long id);
    CustomerAddress create(CustomerAddress address);
    CustomerAddress update(Long id, CustomerAddress addressDetails);
    void delete(Long id);
}