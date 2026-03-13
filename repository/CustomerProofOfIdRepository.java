package com.example.first.repository;

import com.example.first.entity.CustomerProofOfId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerProofOfIdRepository extends JpaRepository<CustomerProofOfId, Long> {
}