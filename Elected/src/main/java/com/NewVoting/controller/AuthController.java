package com.NewVoting.controller;
import com.NewVoting.dtos.request.ChangePasswordRequest;
import com.NewVoting.dtos.request.UserLoginRequest;
import com.NewVoting.dtos.request.UserRegisterRequest;
import com.NewVoting.dtos.response.AuthResponse;
import com.NewVoting.dtos.response.UserResponse;
import com.NewVoting.models.User;
import com.NewVoting.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody UserLoginRequest request) {
        return ResponseEntity.ok(userService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRegisterRequest request) {
        return ResponseEntity.ok(userService.register(request));
    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(@RequestAttribute("user") User user) {
        return ResponseEntity.ok(userService.getCurrentUser(user));
    }
    @PutMapping("/change-password")
    public ResponseEntity<Map<String, String>> changePassword(
            @RequestAttribute("user") User user,
            @Valid @RequestBody ChangePasswordRequest request) {

        userService.changePassword(user, request);

        return ResponseEntity.ok(Map.of("message", "Password changed successfully"));
    }
    @GetMapping("/all")
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

}