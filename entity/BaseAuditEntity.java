package com.example.first.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@MappedSuperclass
public abstract class BaseAuditEntity {
    
    @Column(name = "USER_ID", nullable = false, length = 32)
    private String userId;
    
    @Column(name = "WS_ID", nullable = false, length = 32)
    private String workstationId;
    
    @Column(name = "LOCAL_TS", nullable = false)
    private LocalDateTime localTimestamp;
    
    @Column(name = "HOST_TS", nullable = false)
    private LocalDateTime hostTimestamp;
    
    @Column(name = "RULE_SYSTEM_ID", nullable = false, length = 32)
    private String ruleSystemId;
    
    @Column(name = "LDBID", nullable = false)
    private Integer ldbid;
    
    @Column(name = "ACPT_TS", nullable = false)
    private LocalDateTime acceptanceTimestamp;
    
    @Column(name = "ACPT_TS_UTC_OFST", nullable = false, length = 6)
    private String acceptanceTimestampUtcOffset;
    
    @Column(name = "UUID", length = 36)
    private String uuid;
    
    @PrePersist
    protected void onCreate() {
        this.hostTimestamp = LocalDateTime.now();
        if (this.localTimestamp == null) {
            this.localTimestamp = LocalDateTime.now();
        }
        if (this.acceptanceTimestamp == null) {
            this.acceptanceTimestamp = LocalDateTime.now();
        }
        if (this.uuid == null) {
            this.uuid = java.util.UUID.randomUUID().toString();
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.hostTimestamp = LocalDateTime.now();
    }
    
    // Getters and Setters
    public String getUserId() {
        return userId;
    }
    
    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    public String getWorkstationId() {
        return workstationId;
    }
    
    public void setWorkstationId(String workstationId) {
        this.workstationId = workstationId;
    }
    
    public LocalDateTime getLocalTimestamp() {
        return localTimestamp;
    }
    
    public void setLocalTimestamp(LocalDateTime localTimestamp) {
        this.localTimestamp = localTimestamp;
    }
    
    public LocalDateTime getHostTimestamp() {
        return hostTimestamp;
    }
    
    public void setHostTimestamp(LocalDateTime hostTimestamp) {
        this.hostTimestamp = hostTimestamp;
    }
    
    public String getRuleSystemId() {
        return ruleSystemId;
    }
    
    public void setRuleSystemId(String ruleSystemId) {
        this.ruleSystemId = ruleSystemId;
    }
    
    public Integer getLdbid() {
        return ldbid;
    }
    
    public void setLdbid(Integer ldbid) {
        this.ldbid = ldbid;
    }
    
    public LocalDateTime getAcceptanceTimestamp() {
        return acceptanceTimestamp;
    }
    
    public void setAcceptanceTimestamp(LocalDateTime acceptanceTimestamp) {
        this.acceptanceTimestamp = acceptanceTimestamp;
    }
    
    public String getAcceptanceTimestampUtcOffset() {
        return acceptanceTimestampUtcOffset;
    }
    
    public void setAcceptanceTimestampUtcOffset(String acceptanceTimestampUtcOffset) {
        this.acceptanceTimestampUtcOffset = acceptanceTimestampUtcOffset;
    }
    
    public String getUuid() {
        return uuid;
    }
    
    public void setUuid(String uuid) {
        this.uuid = uuid;
    }
}