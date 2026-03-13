package com.example.first.service;

import com.example.first.entity.CustomerProofOfId;
import java.util.List;
import java.util.Optional;

public interface CustomerProofOfIdService {
    List<CustomerProofOfId> getAll();
    Optional<CustomerProofOfId> getById(Long id);
    CustomerProofOfId create(CustomerProofOfId proof);
    CustomerProofOfId update(Long id, CustomerProofOfId proofDetails);
    void delete(Long id);
}