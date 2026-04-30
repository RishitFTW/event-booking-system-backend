package com.eventbooking.user.controller;

import com.eventbooking.user.dto.ChangePasswordDTO;
import com.eventbooking.user.dto.UserLoginDTO;
import com.eventbooking.user.dto.UserRegisterDTO;
import com.eventbooking.user.dto.UserResponseDTO;
import com.eventbooking.user.dto.UserUpdateDTO;
import com.eventbooking.user.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody UserRegisterDTO userDTO){
        UserResponseDTO user = userService.register(userDTO);
         return ResponseEntity.ok(user);
    }

    // Authenticates user using email and password
    @PostMapping("/auth/login")
    public ResponseEntity<String> login(@RequestBody UserLoginDTO userLoginDTO) {
        return ResponseEntity.ok("User logged in successfully");
    }

    //Fetch User details by userId
    @GetMapping("/user/profile/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Integer id){
        return ResponseEntity.ok(userService.getUserById(id));
    }

    //Update User information
    @PutMapping("/user/profile/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Integer id,
                                                      @RequestBody UserUpdateDTO userUpdateDTO){
        return ResponseEntity.ok(userService.updateUser(id,userUpdateDTO));
    }

    //Delete User
    @DeleteMapping("/user/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    // Get all users with pagination (Admin only)
    @GetMapping("/users")
    public ResponseEntity<Page<UserResponseDTO>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Page<UserResponseDTO> users = userService.getAllUsers(page, limit);

        return ResponseEntity.ok(users);
    }

    //Update user password
    @PutMapping("/user/password/{id}")
    public ResponseEntity<String> changePassword(@PathVariable Integer id,
                                                  @RequestBody ChangePasswordDTO changePasswordDTO){
        userService.changePassword(id,changePasswordDTO);
        return ResponseEntity.ok("Password updated successfully");
    }
}

