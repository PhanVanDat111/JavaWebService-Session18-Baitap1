package com.example.bt1.dto.auth;

import com.example.bt1.dto.user.UserResponse;
import lombok.Builder;

@Builder
public record TokenResponse(
    String accessToken,
    String refreshToken,
    String tokenType,
    UserResponse user
) {
}

