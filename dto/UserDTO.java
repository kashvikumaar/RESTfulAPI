package com.example.first.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class UserDTO {

    private Long userId;

    @NotBlank(message = "User name is required")
    private String userName;

    @NotBlank(message = "User mobile number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be exactly 10 digits")
    private String userMobileNumber;

    public UserDTO() {}

    public UserDTO(Long userId, String userName, String userMobileNumber) {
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
