package com.example.first.service;

import com.example.first.entity.CustomerDetail;
import java.util.List;
import java.util.Optional;

public interface CustomerDetailService {
    List<CustomerDetail> getAllCustomers();
    Optional<CustomerDetail> getCustomerById(Long id);
    CustomerDetail createCustomer(CustomerDetail customer);
    CustomerDetail updateCustomer(Long id, CustomerDetail customerDetails);
    void deleteCustomer(Long id);
}