package com.example.first.repository;

import com.example.first.entity.CustomerContactInformation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerContactInformationRepository extends JpaRepository<CustomerContactInformation, Long> {
}
