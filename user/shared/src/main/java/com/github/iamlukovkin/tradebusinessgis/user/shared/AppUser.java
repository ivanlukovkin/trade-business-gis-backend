package com.github.iamlukovkin.tradebusinessgis.user.shared;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.OffsetDateTime;

public record AppUser(
        Long id,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 50, message = "Username must be between 3 and 50 characters")
        String username,

        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        String password,

        String fullName,

        Role role,

        OffsetDateTime createdAt,

        OffsetDateTime updatedAt
) {
    public AppUser {
        if (role == null) role = Role.ROLE_USER;
    }

    public enum Role {
        ROLE_USER, ROLE_ADMIN
    }
}