package com.NewVoting.dtos.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
@Data
public class UserUpdateRequest {
    @NotBlank(message = "Name is required")
    private String name;

    private String role; // Optional role update
}