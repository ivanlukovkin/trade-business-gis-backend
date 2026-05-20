package com.github.iamlukovkin.tradebusinessgis.user.shared;

import java.time.OffsetDateTime;

public record CartItem(
        Long productId,
        Long userId,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {}
