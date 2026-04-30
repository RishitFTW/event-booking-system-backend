package com.eventbooking.user.service;

import com.eventbooking.user.dto.*;
import com.eventbooking.user.model.User;
import org.springframework.data.domain.Page;

public interface UserService {
    public UserResponseDTO register(UserRegisterDTO userDTO);
    public UserResponseDTO login(UserLoginDTO userLoginDTO);
    public UserResponseDTO getUserById(Integer id);
    public UserResponseDTO updateUser(Integer id, UserUpdateDTO userUpdateDTO);
    public void deleteUser(Integer id);
    public Page<UserResponseDTO> getAllUsers(int page, int limit);
    public void changePassword(Integer id, ChangePasswordDTO changePasswordDTO);
}
