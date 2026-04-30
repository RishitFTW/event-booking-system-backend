package com.eventbooking.user.dto;

import lombok.Data;

@Data
public class UserRegisterDTO {
    private String name;
    private String email;
    private String password;
    private String phn;
    private String role;
    private String referralCode;
}
