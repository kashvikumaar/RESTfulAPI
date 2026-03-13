package com.example.first.service;

import com.example.first.entity.BaseAuditEntity;
import org.springframework.stereotype.Service;

@Service
public class AuditService {
    
    public void setDefaultAuditFields(BaseAuditEntity entity) {
        if (entity.getUserId() == null) {
            entity.setUserId("SYSTEM");
        }
        if (entity.getWorkstationId() == null) {
            entity.setWorkstationId("WS_DEFAULT");
        }
        if (entity.getRuleSystemId() == null) {
            entity.setRuleSystemId("CUSTOMER_MODULE");
        }
        if (entity.getLdbid() == null) {
            entity.setLdbid(1);
        }
        if (entity.getAcceptanceTimestampUtcOffset() == null) {
            entity.setAcceptanceTimestampUtcOffset("+05:30");
        }
    }
    
    public void updateAuditFields(BaseAuditEntity existing, BaseAuditEntity updates) {
        if (updates.getUserId() != null) {
            existing.setUserId(updates.getUserId());
        }
        if (updates.getWorkstationId() != null) {
            existing.setWorkstationId(updates.getWorkstationId());
        }
        if (updates.getRuleSystemId() != null) {
            existing.setRuleSystemId(updates.getRuleSystemId());
        }
    }
}