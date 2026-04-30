package com.eventbooking.user.dto;

import lombok.Data;

@Data
public class UserResponseDTO {
    private int userId;
    private String role;
    private String name;
    private String email;
    private String phn;
    private String referralCode;
}
