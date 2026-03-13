package com.example.first.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, length = 100)
    private String userName;

    @Column(nullable = false, length = 20, unique = true)
    private String userMobileNumber;

    public UserEntity() {}

    public UserEntity(Long userId, String userName, String userMobileNumber) {
        this.userId = userId;
        this.userName = userName;
        this.userMobileNumber = userMobileNumber;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getUserMobileNumber() { return userMobileNumber; }
    public void setUserMobileNumber(String userMobileNumber) { this.userMobileNumber = userMobileNumber; }
}
