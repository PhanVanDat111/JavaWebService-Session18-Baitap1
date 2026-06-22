package com.example.bt1.dto.review;

import java.time.LocalDateTime;
import lombok.Builder;

@Builder
public record ReviewResponse(
    Long id,
    Long productId,
    String productName,
    String reviewerEmail,
    Integer rating,
    String comment,
    LocalDateTime createdDate
) {
}

