package com.eventbooking.user.dto;

import lombok.Data;

@Data
public class UserUpdateDTO {
    private String name;
    private String phn;
    private String referralCode;
}