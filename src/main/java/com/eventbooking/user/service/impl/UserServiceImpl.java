package com.eventbooking.user.service.impl;

import com.eventbooking.constants.AppConstants;
import com.eventbooking.exception.InvalidInputException;
import com.eventbooking.exception.UserAlreadyExistsException;
import com.eventbooking.exception.UserNotFoundException;
import com.eventbooking.user.mapper.mapper;
import com.eventbooking.user.dto.*;
import com.eventbooking.user.model.User;
import com.eventbooking.user.repository.UserRepository;
import com.eventbooking.user.service.UserService;
import com.eventbooking.utils.AppUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
           this.userRepository=userRepository;
    }


    public UserResponseDTO register(UserRegisterDTO userDTO){
        try {
            // Validate name
            if (AppUtils.isNullOrEmpty(userDTO.getName()))
                throw new InvalidInputException("NAME "+ AppConstants.REQUIRED);

            // Validate email format
            if (!AppUtils.isValidEmail(userDTO.getEmail()))
                throw new InvalidInputException("EMAIL "+ AppConstants.INVALID_INPUT);

            // Validate password
            if (!AppUtils.isValidPassword(userDTO.getPassword())){
                throw new InvalidInputException("PASSWORD LENGTH MUST BE ATLEAST 8 CHARACTERS LONG");
            }

            // Validate role
            if (AppUtils.isNullOrEmpty(userDTO.getRole()))
                throw new InvalidInputException("Role " + AppConstants.REQUIRED);

            // Check if email already exists
            if(userRepository.findByEmail(userDTO.getEmail()).isPresent()){
                throw new UserAlreadyExistsException("User already exists");
            }
            User user = new User();
            user.setName(userDTO.getName());
            user.setEmail(userDTO.getEmail());
            user.setPassword(userDTO.getPassword());
            user.setPhn(userDTO.getPhn());
            user.setReferralCode(userDTO.getReferralCode());
            user.setRole(userDTO.getRole());

            return mapper.toUserDTO(userRepository.save(user));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public UserResponseDTO login(UserLoginDTO userLoginDTO){
        try {
            if(!AppUtils.isValidEmail(userLoginDTO.getEmail())){
                throw new InvalidInputException("EMAIL "+ AppConstants.INVALID_INPUT);
            }
            if(!AppUtils.isValidPassword(userLoginDTO.getPassword())){
                throw new InvalidInputException("PASSWORD LENGTH MUST BE ATLEAST 8 CHARACTERS LONG");
            }
            User user = userRepository.findByEmail(userLoginDTO.getEmail())
                    .orElseThrow(()-> new UserNotFoundException("User not found"));
            if(!user.getPassword().equals(userLoginDTO.getPassword())){
                throw new InvalidInputException("Invalid Credentials");
            }
            return mapper.toUserDTO(user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public UserResponseDTO getUserById(Integer id){
        try {
            User user = userRepository.findById(id)
                    .orElseThrow(()->(new UserNotFoundException("User not found")));
            return mapper.toUserDTO(user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public UserResponseDTO updateUser(Integer id, UserUpdateDTO userUpdateDTO){
        try {
            User user = userRepository.findById(id)
                    .orElseThrow(()->( new UserNotFoundException("User not found")));

            if(!AppUtils.isNullOrEmpty(userUpdateDTO.getName())){
                user.setName(userUpdateDTO.getName());
            }
            if(!AppUtils.isNullOrEmpty(userUpdateDTO.getPhn())){
                user.setPhn(userUpdateDTO.getPhn());
            }
            if(!AppUtils.isNullOrEmpty(userUpdateDTO.getReferralCode())){
                user.setReferralCode(userUpdateDTO.getReferralCode());
            }

            return mapper.toUserDTO(userRepository.save(user));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteUser(Integer id){
        try {
            User user = userRepository.findById(id)
                    .orElseThrow(()->(new UserNotFoundException("User not found")));
            userRepository.delete(user);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public Page<UserResponseDTO> getAllUsers(int page, int limit){
        try {
            //creating a pagination config object
            Pageable pageable = PageRequest.of(page,limit);
            Page<User> users = userRepository.findAll(pageable);
            return users.map(user->mapper.toUserDTO(user));

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    public void changePassword(Integer id, ChangePasswordDTO changePasswordDTO){
        try {
            User user = userRepository.findById(id)
                    .orElseThrow(()->(new UserNotFoundException("User not found")));
            if(!user.getPassword().equals(changePasswordDTO.getOldPassword())){
                throw new InvalidInputException("Incorrect Password");
            }
            if (!AppUtils.isValidPassword(changePasswordDTO.getNewPassword())) {
                throw new InvalidInputException("Invalid new password");
            }
            user.setPassword(changePasswordDTO.getNewPassword());
            userRepository.save(user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
