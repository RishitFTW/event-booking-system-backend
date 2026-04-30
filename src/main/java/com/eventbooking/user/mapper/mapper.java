package com.eventbooking.user.mapper;

import com.eventbooking.user.dto.UserResponseDTO;
import com.eventbooking.user.model.User;

public class mapper {

    public static UserResponseDTO toUserDTO(User user){
        UserResponseDTO dto = new UserResponseDTO();
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setPhn(user.getPhn());
        dto.setUserId(user.getUserId());
        dto.setReferralCode(user.getReferralCode());
        return dto;
    }
}
