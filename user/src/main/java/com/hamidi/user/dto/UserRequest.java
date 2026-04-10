package com.hamidi.user.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserRequest(
        Long id,
        @NotNull(message = "First name cannot be null")
        String firstName,
        @NotNull(message = "Last name cannot be null")
        String lastName,
        @Column(unique = true, nullable = false)
        @Email(message = "Email should be valid")
        String email,
        @Column(nullable = false)
        @Size(min = 6, message = "Password must be at least 6 characters long")
        String password
) {
}
