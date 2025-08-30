package com.NewVoting.services.implem;

import com.NewVoting.dtos.request.*;
import com.NewVoting.dtos.response.AuthResponse;
import com.NewVoting.dtos.response.UserResponse;
import com.NewVoting.enums.Role;
import com.NewVoting.exceptions.BadRequestException;
import com.NewVoting.exceptions.ResourceAlreadyExistsException;
import com.NewVoting.exceptions.ResourceNotFoundException;
import com.NewVoting.exceptions.UnauthorizedException;
import com.NewVoting.mapper.UserMapper;
import com.NewVoting.models.User;
import com.NewVoting.repository.UserRepository;
import com.NewVoting.security.JwtTokenProvider;
import com.NewVoting.services.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserMapper userMapper;

    @Override
    public AuthResponse login(UserLoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getEmail(),
                            request.getPassword()
                    )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            User user = userRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new ResourceNotFoundException("User", "email", request.getEmail()));

            if (!user.isEnabled()) {
                throw new UnauthorizedException("Account is not activated");
            }

            String accessToken = jwtTokenProvider.generateToken(authentication);
            String refreshToken = jwtTokenProvider.generateRefreshToken(authentication);

            return new AuthResponse(
                    accessToken,
                    refreshToken,
                    user.getEmail(),
                    user.getName(),
                    user.getRole().name()
            );
        } catch (BadCredentialsException e) {
            throw new UnauthorizedException("Invalid email or password");
        }
    }

    @Override
    @Transactional
    public UserResponse register(UserRegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResourceAlreadyExistsException("User", "email", request.getEmail());
        }

        User user = userMapper.userRegisterRequestToUser(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        try {
            user.setRole(request.getRole() == null || request.getRole().isEmpty()
                    ? Role.ROLE_USER
                    : Role.fromString(request.getRole()));
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid role specified. Available roles: " + Role.getAvailableRoles());
        }

        user.setEnabled(true);
        User savedUser = userRepository.save(user);
        return userMapper.userToUserResponse(savedUser);
    }

    @Override
    public UserResponse getCurrentUser(User user) {
        return userMapper.userToUserResponse(user);
    }

    @Override
    @Transactional
    public UserResponse updateUser(User user, UserUpdateRequest request) {
        if (request.getName() != null && !request.getName().isBlank()) {
            user.setName(request.getName());
        }

        if (request.getRole() != null && !request.getRole().isBlank()) {
            try {
                user.setRole(Role.fromString(request.getRole()));
            } catch (IllegalArgumentException e) {
                throw new BadRequestException("Invalid role specified. Available roles: " + Role.getAvailableRoles());
            }
        }

        User updatedUser = userRepository.save(user);
        return userMapper.userToUserResponse(updatedUser);
    }

    @Override
    @Transactional
    public void changePassword(User user, ChangePasswordRequest request) {
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
            throw new BadRequestException("Current password is incorrect");
        }

        if (request.getCurrentPassword().equals(request.getNewPassword())) {
            throw new BadRequestException("New password must be different from current password");
        }

        if (request.getNewPassword().length() < 6) {
            throw new BadRequestException("Password must be at least 6 characters");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void requestPasswordReset(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email));

        String resetToken = jwtTokenProvider.generatePasswordResetToken(user);
        user.setResetToken(resetToken);
        userRepository.save(user);
    }

//    @Override
//    @Transactional
//    public void resetPassword(ResetPasswordRequest request) {
//        if (!jwtTokenProvider.validateToken(request.getToken())) {
//            throw new BadRequestException("Invalid or expired reset token");
//        }
//
//        Long userId = jwtTokenProvider.getUserIdFromJWT(request.getToken());
//        User user = userRepository.findById(userId)
//                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));
//
//        if (!request.getToken().equals(user.getResetToken())) {
//            throw new BadRequestException("Invalid reset token");
//        }
//
//        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
//        user.setResetToken(null);
//        userRepository.save(user);
//    }
@Override
@Transactional
public void resetPassword(ResetPasswordRequest request) {
    if (!jwtTokenProvider.validateToken(request.getToken())) {
        throw new BadRequestException("Invalid or expired reset token");
    }

    Long userId = jwtTokenProvider.getUserIdFromJWT(request.getToken());
    User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

    if (user.getResetToken() == null || !request.getToken().equals(user.getResetToken())) {
        throw new BadRequestException("Invalid reset token");
    }

    user.setPassword(passwordEncoder.encode(request.getNewPassword()));
    user.setResetToken(null); // ✅ Invalidate token after use
    userRepository.save(user);
}


    @Override
    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::userToUserResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        return userMapper.userToUserResponse(user);
    }

    @Override
    @Transactional
    public UserResponse updateUserRole(Long userId, String role) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        try {
            user.setRole(Role.fromString(role));
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Invalid role specified. Available roles: " + Role.getAvailableRoles());
        }

        User updatedUser = userRepository.save(user);
        return userMapper.userToUserResponse(updatedUser);
    }

    @Override
    @Transactional
    public void deleteUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        user.setEnabled(false);
        userRepository.save(user);
    }


}