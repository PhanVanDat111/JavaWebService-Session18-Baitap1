package com.example.bt1.dto.user;

import lombok.Builder;

@Builder
public record UserResponse(
    Long id,
    String phone,
    String email,
    String role
) {
}

