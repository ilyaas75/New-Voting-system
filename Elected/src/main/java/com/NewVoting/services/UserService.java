package com.NewVoting.services;

import com.NewVoting.dtos.request.*;
import com.NewVoting.dtos.response.AuthResponse;
import com.NewVoting.dtos.response.UserResponse;
import com.NewVoting.models.User;

import java.util.List;

public interface UserService {
    AuthResponse login(UserLoginRequest request);
    UserResponse register(UserRegisterRequest request);
    UserResponse getCurrentUser(User user);
    UserResponse updateUser(User user, UserUpdateRequest request);
    void changePassword(User user, ChangePasswordRequest request);
    void requestPasswordReset(String email);
    void resetPassword(ResetPasswordRequest request);
    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long id);
    UserResponse updateUserRole(Long userId, String role);
    void deleteUser(Long userId);


}