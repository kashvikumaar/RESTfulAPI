package com.example.first.repository;

import com.example.first.entity.CustomerIdentification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerIdentificationRepository extends JpaRepository<CustomerIdentification, Long> {
}